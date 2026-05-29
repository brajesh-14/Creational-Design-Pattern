package creationalDesign.prototype;

/*
* Deep Copy means copying the main object as well as all nested objects,
* so the original and cloned objects become completely independent.
* Any changes we make to original or cloned will not affect the other.
* */
public class Person implements Cloneable{

    String name;
    Passport passport;

    Person(String name, Passport passport){
        this.name = name;
        this.passport = passport;
    }

    public Person clone() throws CloneNotSupportedException{

        Person clonedPerson = (Person) super.clone();

        clonedPerson.passport = passport.clone();

        return clonedPerson;
    }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Passport: "+passport);
        System.out.println();
    }

    public static void main(String[] args) throws CloneNotSupportedException {

        Passport passport1 = new Passport("IND123");

        Person p1 = new Person("Pankaj", passport1);

        Person p2 = p1.clone();

        p2.name = "Vijay";
        p2.passport.passportNumber = "IND987";

        System.out.println("Original Object");
        p1.display();

        System.out.println("Cloned Object");
        p2.display();

    }
}
