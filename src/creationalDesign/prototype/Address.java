package creationalDesign.prototype;

import creationalDesign.builder.Student;

/*
* This is a Shallow copy where are copying the outer structure only
* and share the references of nested objects.
* Here, if we make any changes to the original object then will also reflect in the copied or cloned object.
* because both objects share the same reference.
* */
public class Address {

    String city;

    @Override
    public String toString() {
        return city;
    }
}

class Students implements Cloneable{
    String name;
    Address address;

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void display(){
        System.out.println(name+" "+address);
    }

    public static void main(String[] args) throws CloneNotSupportedException {

        Address address1 = new Address();
        address1.city = "Nawada";

        Students st1 = new Students();
        st1.name = "Pankaj";
        st1.address = address1;

        st1.display();

        Students st2 = (Students) st1.clone();
        st2.name ="Ajay";
        st2.address.city = "Mumbai";

        System.out.println("\nAfter Cloning and Modification:");
        st1.display();
        st2.display();
    }
}
