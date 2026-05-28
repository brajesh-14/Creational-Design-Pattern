package creationalDesign.builder;

public class Student {

    private String name;
    private int age;
    private String city;

    Student(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public String toString(){
        return name+" "+age+" "+city;
    }
}
