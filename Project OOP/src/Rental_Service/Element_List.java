package Rental_Service;

public class Element_List {
    public Vehicle value;     //Value of the element
    public Element_List next;      //pointer on the next element

    public Element_List(){      //create the initialization
        Vehicle temp = new Vehicle();
        this.value = temp;
        this.next = null;
    }

    //set method
    public void setValue(Vehicle value){
        this.value = value;
    }

    public void setNext(Element_List next){
        this.next = next;
    }

    //get method
    public Vehicle getValue(){
        return this.value;
    }

    public Element_List getNext(){
        return this.next;
    }
}
