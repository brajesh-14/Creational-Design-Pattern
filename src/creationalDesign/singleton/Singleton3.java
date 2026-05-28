package creationalDesign.singleton;

/*
* This is the optimized version of lazy singleton, called Synchronized Singleton.
* Using synchronized makes sure that only one thread at a time can execute getInstance().
*
* Using synchronized every time while creating the singleton object is expensive and may decrease the performance of program.
* */
public class Singleton3 {

    private static Singleton3 instance;

    private Singleton3(){}

    public static synchronized Singleton3 getInstance(){
        if(instance == null){
            instance = new Singleton3();
        }
        return instance;
    }

    public static void main(String[] args) {
        Singleton3 instance1 = Singleton3.getInstance();
        Singleton3 instance2 = Singleton3.getInstance();

        System.out.println(instance1 == instance2);
        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());
    }
}
