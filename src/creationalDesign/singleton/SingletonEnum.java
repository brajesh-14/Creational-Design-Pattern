package creationalDesign.singleton;
/*
* This is called as Enum Singleton
* Enum Singleton Is Best because:
* 1. Thread-Safe Automatically  (JVM handles enum creation internally.)
* 2. Reflection Safe   (Normal Singleton can break using Reflection.)
* 3. Serialization Safe  (Normal Singleton can break during: Serialization + Deserialization)
*     because deserialization may create new object.
* 4. Prevents Cloning  (Enum objects cannot be cloned.)
* */
public enum SingletonEnum{
    INSTANCE;
}

/*
*  Internally SingletonEnum behaves almost like:

* public final class SingletonEnum {

    public static final SingletonEnum INSTANCE =
            new SingletonEnum();

    private SingletonEnum(){}

}

* */
