package creationalDesign.singleton;

/*
 * This is called eager instantiation, because Object created immediately(at class loading time).
 * It is Thread-safe automatically, Because JVM creates object only once during class loading.
 *
 * Disadvantage is that as soon as Application starts Singleton object created even if not in use
* */
public class Singleton2 {

    private static final Singleton2 instance = new Singleton2();

    private Singleton2(){}

    public static Singleton2 getInstance(){
        return instance;
    }

    public static void main(String[] args) {
        Singleton2 instance1 = Singleton2.getInstance();
        Singleton2 instance2 = Singleton2.getInstance();

        System.out.println(instance1 == instance2);
        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());
    }
}
