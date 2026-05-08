package Rental_Service;

public class Search {
    public Vehicle searchWithPlate(String plate, Element_List l){
        if(l == null){ //if the list of Vehicle is Empty
            return null;
        }else{
            if(l.value.licensePlate.equalsIgnoreCase(plate)){
                return l.value;
            }else{
                return searchWithPlate(plate, l.getNext()); //Recursion is used to process all the data
            }
        }
    }
}
