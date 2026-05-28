package creationalDesign.singleton;

/*
* This is called lazy instantiation, because Object created only when needed.
*
* The main problem with using this method is that it is not thread-safe.
* If we use two or more threads, then both threads will check at the same time and get null and create the object.
* So, this will violets the singleton principle.
* */
public class Singleton1 {

    private static Singleton1 instance;

    private Singleton1(){}

    public static Singleton1 getInstance(){
        if(instance == null){           // here, checking if null then only creating object
            instance = new Singleton1();
        }
        return instance;
    }

    public static void main(String[] args) {
        Singleton1 instance1 = Singleton1.getInstance();  // for 1st time instance == null is true, so object is created
        Singleton1 instance2 = Singleton1.getInstance();  // for 2nd time instance == null is false, so object is not created again

        System.out.println(instance1 == instance2);
        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());
    }

}
