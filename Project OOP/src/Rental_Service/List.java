package Rental_Service;

public class List extends Element_List {
    Element_List first;     //The first value of the list

    public boolean isEmpty() {      //check if it is empty
        return first == null;
    }       //Test if the List is Empty

    public Element_List getFirst() {        //return the first element of the list
        return first;
    }       //Return the first value of the list

    public void addStart(Vehicle value) {       //Add a Value in the start of the list
        Element_List temp = new Element_List();
        temp.setValue(value);
        temp.setNext(this.first);
        this.first = temp;
    }

    public int getLongueur() {      //Return the number of values in the list
        int i = 0;
        Element_List temp = first;
        while (temp != null) {
            i++;
            temp = temp.getNext();
        }
        return i;
    }

    public void delete(Vehicle v) {     //Delete a specific v value
        if (isEmpty()) {
            return;
        }
        if (first.getValue() != null && first.getValue().equals(v)) {
            first = first.getNext();
            return;
        }
        Element_List current = first;
        while (current.getNext() != null) {
            if (current.getNext().getValue() != null && current.getNext().getValue().equals(v)) {
                current.setNext(current.getNext().getNext());
                return;
            }
            current = current.getNext();
        }
    }

    public void addEnd(Vehicle v) {     //Add a value at the end
        Element_List temp = new Element_List();
        temp.setValue(v);

        if (isEmpty()) {
            first = temp;
        } else {
            Element_List dernier = getLastElement();
            dernier.setNext(temp);
        }
    }

    private Element_List getLastElement() {     //Return the last element
        Element_List dernier= first;
        while (dernier.getNext() != null) {
            dernier= dernier.getNext();
        }
        return dernier;
    }
}
