package creationalDesign.builder;

public class StudentBuilder {

    private String name;
    private int age;
    private String city;

    public StudentBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public StudentBuilder setAge(int age) {
        this.age = age;
        return this;
    }

    public StudentBuilder setCity(String city) {
        this.city = city;
        return this;
    }

    public Student build(){
        return new Student(name, age, city);
    }

    public static void main(String[] args) {

        Student student = new StudentBuilder()
                .setName("Mohan")
                .setAge(24)
                .setCity("Warisaliganj")
                .build();

        System.out.println(student);
    }
}
