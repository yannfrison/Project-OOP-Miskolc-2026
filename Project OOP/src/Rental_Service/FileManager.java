package Rental_Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    //Save a list in a file
    public static void saveListToFile(List vehicleList, String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("../" + fileName))) {
            Element_List current = vehicleList.getFirst();

            while (current != null) {       //end if the list is Empty
                Vehicle v = current.getValue();
                if (v != null) {
                    StringBuilder line = new StringBuilder();
                    //The common values
                    line.append(v.getBrand()).append(";")
                            .append(v.getModel()).append(";")
                            .append(v.getPricePerDay()).append(";")
                            .append(v.getLicensePlate()).append(";")
                            .append(v.getAvailable()).append(";")
                            .append(v.type.name()).append(";")
                            .append(v.getNumberOfKilometer()).append(";")
                            .append(v.getLastControlDate()).append(";")
                            .append(v.getBuildingDate()).append(";")
                            .append(v.getColor().name());
                    //Specific values
                    if (v instanceof Car) {
                        Car c = (Car) v;
                        line.append(";").append(c.getNumberOfSeats())
                                .append(";").append(c.getNumberOfDoors())
                                .append(";").append(c.getTrunkCapacity())
                                .append(";").append(c.getIsAutomatic());
                    } else if (v instanceof Truck) {
                        Truck t = (Truck) v;
                        line.append(";").append(t.getMaxLoadCapacity())
                                .append(";").append(t.getCargoVolume())
                                .append(";").append(t.getNumberOfAxles());
                    } else if (v instanceof Motorcycle) {
                        Motorcycle m = (Motorcycle) v;
                        line.append(";").append(m.getEngineDisplacement())
                                .append(";").append(m.getHasSidecar())
                                .append(";").append(m.getMinimumAge());
                    }

                    bw.write(line.toString());
                    bw.newLine();
                }
                current = current.getNext();
            }
            System.out.println("Data load in : " + fileName);

        } catch (IOException e) {
            System.err.println("Writing error in " + fileName + " : " + e.getMessage());        //If we have a error during the writing
        }
    }

    //read the file to load the values
    public static List loadListFromFile(String fileName, String category) {
        List loadedList = new List();

        try (BufferedReader br = new BufferedReader(new FileReader("../" + fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
                //For the car
                if (category.equals("car") && data.length >= 14) {
                    Car c = new Car(
                            data[0], data[1], Double.parseDouble(data[2]), data[3], Vehicle.Type.valueOf(data[5]),
                            Integer.parseInt(data[6]), data[7], data[8], Vehicle.Color.valueOf(data[9]), // Fin des infos communes
                            Integer.parseInt(data[10]), Integer.parseInt(data[11]), Double.parseDouble(data[12]), Boolean.parseBoolean(data[13]) // Infos spécifiques
                    );
                    c.setAvailable(Boolean.parseBoolean(data[4]));
                    loadedList.addEnd(c);
                }
                //For the Truck
                else if (category.equals("truck") && data.length >= 13) {
                    Truck t = new Truck(
                            data[0], data[1], Double.parseDouble(data[2]), data[3], Vehicle.Type.valueOf(data[5]),
                            Integer.parseInt(data[6]), data[7], data[8], Vehicle.Color.valueOf(data[9]),
                            Double.parseDouble(data[10]), Double.parseDouble(data[11]), Integer.parseInt(data[12])
                    );
                    t.setAvailable(Boolean.parseBoolean(data[4]));
                    loadedList.addEnd(t);
                }
                //For the Motorcycle
                else if (category.equals("motorcycle") && data.length >= 13) {
                    Motorcycle m = new Motorcycle(
                            data[0], data[1], Double.parseDouble(data[2]), data[3], Vehicle.Type.valueOf(data[5]),
                            Integer.parseInt(data[6]), data[7], data[8], Vehicle.Color.valueOf(data[9]),
                            Integer.parseInt(data[10]), Boolean.parseBoolean(data[11]), Integer.parseInt(data[12])
                    );
                    m.setAvailable(Boolean.parseBoolean(data[4]));
                    loadedList.addEnd(m);
                }
            }
            System.out.println("Data loads from : " + fileName);

        } catch (IOException e) {
            System.out.println("File does't find " + fileName + ", creation a new list");
        }

        return loadedList;
    }

    //Save the Rental History in the file
    public static void saveDataRentalHistory(Vehicle v) {
        if (v == null) {
            System.err.println("Error Vehicle undefined");
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = now.format(formatter);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("../data_rental_history.txt", true))) {
            String line = formattedDateTime + ";" +
                    v.getLicensePlate() + ";" +
                    v.getAvailable();

            bw.write(line);
            bw.newLine();
            System.out.println("Rental data saved at: " + formattedDateTime);

        } catch (IOException e) {
            System.err.println("Error during the file writing: " + e.getMessage());
        }
    }
}