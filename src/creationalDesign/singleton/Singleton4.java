package creationalDesign.singleton;

/*
* This Is Called Double-Checked Locking, because it checks two times.
* Avoid synchronization if object already exists by checking before applying lock, hence performance does not degrade
*
* */
public class Singleton4 {

    private static volatile Singleton4 instance;

    private Singleton4(){}

    public static Singleton4 getInstance(){

        // first check
        if(instance == null){
            // applying class level lock on Singleton class because we are using static method
            synchronized (Singleton4.class){
                // second check
                if(instance == null){
                    instance = new Singleton4();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
        Singleton4 instance1 = Singleton4.getInstance();
        Singleton4 instance2 = Singleton4.getInstance();

        System.out.println(instance1 == instance2);
        System.out.println(instance1.hashCode());
        System.out.println(instance1.hashCode());
    }
}
