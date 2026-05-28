package creationalDesign.singleton;

/*
* This is Static Inner Class Singleton.
* It provides lazy initialization and thread safety using JVM class loading mechanism without using synchronized, volatile, and double-checked locking.
*
* The Singleton object is created inside Helper class and JVM loads this inner class only when needed.
* (Object is NOT created during class loading, It is created only when getInstance() is called first time. This provides Lazy Initialization)
* */
public class Singleton5 {

    private Singleton5(){}

    private static class Helper{

        private static final Singleton5 instance = new Singleton5();
    }

    public static Singleton5 getInstance(){
        return Helper.instance;
    }

    public static void main(String[] args) {

        Singleton5 instance1 = Singleton5.getInstance();
        Singleton5 instance2 = Singleton5.getInstance();

        System.out.println(instance1 == instance2);
    }
}
