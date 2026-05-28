package creationalDesign.prototype;
/*
* This is a prototype design pattern where just cloning the original object.
* */
public class Student implements Cloneable{

    int id;
    String name;

    Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void display(){
        System.out.println(id+" "+name);
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        Student s1 = new Student(1, "Brajesh");
        s1.display();

        Student s2 = (Student) s1.clone();
        s2.name = "Shubham";
        s2.display();
    }
}
