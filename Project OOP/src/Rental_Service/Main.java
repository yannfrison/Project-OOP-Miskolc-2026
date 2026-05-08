package Rental_Service;

public class Main {
    public static void main(String[] args){
        List listCar = FileManager.loadListFromFile("backupcar.txt", "car"); //Load the backup if it exists
        List listTruck = FileManager.loadListFromFile("backuptruck.txt", "truck"); //Load the backup if it exists
        List listMotorcycle = FileManager.loadListFromFile("backupmotorcycle.txt", "motorcycle"); //Load the backup if it exists
        Input in = new Input(); //create a Input variable
        Search s = new Search(); //create a Seach variable
        FileManager f = new FileManager(); //Create a Filemanager variable
        boolean ending = false; //create the ending variable
        System.out.println("-----------Start of the program-------------");
        while (!ending){
            switch (in.InputUser()){
                //add a new vehicle in the list
                case "add":
                    switch(in.InputAddVehicle()){
                        case "car":
                            Car c = new Car();
                            listCar.addEnd(c.addCar());
                            break;
                        case "truck":
                            Truck t = new Truck();
                            listTruck.addEnd(t.addTruck());
                            break;
                        case "motorcycle":
                            Motorcycle m = new Motorcycle();
                            listMotorcycle.addEnd(m.addMotorcycle());
                            break;
                    }
                    break;
                    //delete a vehicle with a vehicle's plate
                case "delete":
                    switch(in.InputDeleteVehicle()){
                        case "car":
                            listCar.delete(s.searchWithPlate(in.InputLicensePlate(), listCar.first));
                            break;
                        case "truck":
                            listTruck.delete(s.searchWithPlate(in.InputLicensePlate(), listTruck.first));
                            break;
                        case "motorcycle":
                            listMotorcycle.delete(s.searchWithPlate(in.InputLicensePlate(), listMotorcycle.first));
                            break;
                    }
                    break;
                    //change the available's state to false
                case "rent":
                    switch(in.InputSearchVehicle()){
                        case "car":
                            Vehicle foundCar = s.searchWithPlate(in.InputLicensePlate(), listCar.first);
                            if (foundCar != null) {
                                try {
                                    foundCar.RentVehicle();
                                    System.out.println("Car rent");
                                    f.saveDataRentalHistory(foundCar); //add the vehicle's information in a log file with the state renting
                                } catch (UnavailableVehicleException e) {
                                    System.out.println(e.getMessage());
                                }
                            } else {
                                System.out.println("Vehicle doesn't find");
                            }
                            break;
                        case "truck":
                            Vehicle foundTruck = s.searchWithPlate(in.InputLicensePlate(), listTruck.first);
                            if (foundTruck != null) {
                                try {
                                    foundTruck.RentVehicle();
                                    System.out.println("Truck rent");
                                    f.saveDataRentalHistory(foundTruck);
                                } catch (UnavailableVehicleException e) {
                                    System.out.println(e.getMessage());
                                }
                            } else {
                                System.out.println("Vehicle doesn't find");
                            }
                            break;
                        case "motorcycle":
                            Vehicle foundMotorcycle = s.searchWithPlate(in.InputLicensePlate(), listMotorcycle.first);
                             if (foundMotorcycle != null) {
                                try {
                                    foundMotorcycle.RentVehicle();
                                    System.out.println("Motorcycle rent");
                                    f.saveDataRentalHistory(foundMotorcycle);
                                } catch (UnavailableVehicleException e) {
                                    System.out.println(e.getMessage());
                                }
                            } else {
                                System.out.println("Vehicle doesn't find");
                            }
                            break;
                    }
                    break;
                    //change the available's state to true
                case "return":
                     switch(in.InputSearchVehicle()){
                        case "car":
                            Vehicle carToReturn = s.searchWithPlate(in.InputLicensePlate(), listCar.first);
                            if (carToReturn != null) {
                                carToReturn.ReturnVehicle();
                                System.out.println("Car founded");
                                f.saveDataRentalHistory(carToReturn); //add the vehicle's information in a log file with the state available
                            } else {
                                System.out.println("Car unavailable");
                            }
                            break;
                        case "truck":
                            Vehicle truckToReturn = s.searchWithPlate(in.InputLicensePlate(), listTruck.first);
                            if (truckToReturn != null) {
                                truckToReturn.ReturnVehicle();
                                System.out.println("Truck founded");
                                f.saveDataRentalHistory(truckToReturn);
                            } else {
                                System.out.println("Truck unavailable");
                            }
                            break;
                        case "motorcycle":
                            Vehicle motoToReturn = s.searchWithPlate(in.InputLicensePlate(), listMotorcycle.first);
                            if (motoToReturn != null) {
                                motoToReturn.ReturnVehicle();
                                System.out.println("Motorcycle founded");
                                f.saveDataRentalHistory(motoToReturn);
                            } else {
                                System.out.println("Motorcycle unavailable");
                            }
                            break;
                    }
                    break;
                    //change a Vehicle's information
                case "change":
                    switch(in.InputChangeVehicle()) {
                        case "car":
                            Vehicle foundCar = s.searchWithPlate(in.InputLicensePlate(), listCar.first);
                            if (foundCar != null) {
                                Car c = (Car) foundCar;
                                c.CarInformationChange();
                                System.out.println("Car information updated");
                            } else {
                                System.out.println("Vehicle not found");
                            }
                            break;

                        case "truck":
                            Vehicle foundTruck = s.searchWithPlate(in.InputLicensePlate(), listTruck.first);
                            if (foundTruck != null) {
                                Truck t = (Truck) foundTruck;
                                t.TruckInformationChange();
                                System.out.println("Truck information updated");
                            } else {
                                System.out.println("Vehicle not found");
                            }
                            break;

                        case "motorcycle":
                            Vehicle foundMotorcycle = s.searchWithPlate(in.InputLicensePlate(), listMotorcycle.first);
                            if (foundMotorcycle != null) {
                                Rental_Service.Motorcycle m = (Motorcycle) foundMotorcycle;
                                m.MotorcycleInformationChange();
                                System.out.println("Motorcycle information updated");
                            } else {
                                System.out.println("Vehicle not found");
                            }
                            break;
                    }
                    break;
                    //Create a backup of the lists
                case "backup":
                    FileManager.saveListToFile(listCar, "backupcar.txt");
                    FileManager.saveListToFile(listTruck, "backuptruck.txt");
                    FileManager.saveListToFile(listMotorcycle, "backupmotorcycle.txt");
                    System.out.println("Do");
                    break;
                    //Load a backup of the lists
                case "recovery":
                    listCar = FileManager.loadListFromFile("backupcar.txt", "car");
                    listTruck = FileManager.loadListFromFile("backuptruck.txt", "truck");
                    listMotorcycle = FileManager.loadListFromFile("backupmotorcycle.txt", "motorcycle");
                    System.out.println("Do");
                    break;
                    //filter the list with different variable
                case "filter":
                    FilterManager fm = new FilterManager();
                    switch(in.InputSearchVehicle()){
                        case "car":
                            fm.searchCarWithFilter(listCar);
                            break;
                        case "truck":
                            fm.searchTruckWithFilter(listTruck);
                            break;
                        case "motorcycle":
                            fm.searchMotorcycleWithFilter(listMotorcycle);
                            break;
                    }
                    break;
                    //end the program
                case "end":
                    ending = true;
                    System.out.println("GoodBye");
                    FileManager.saveListToFile(listCar, "backupcar.txt");
                    FileManager.saveListToFile(listTruck, "backuptruck.txt");
                    FileManager.saveListToFile(listMotorcycle, "backupmotorcycle.txt");
                    break;
                default:
                    break;
            }
        }

    }
}
