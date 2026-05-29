package creationalDesign.prototype;

public class Passport implements Cloneable{

    String passportNumber;

    Passport(String passportNumber){
        this.passportNumber = passportNumber;
    }

    @Override
    public Passport clone() throws CloneNotSupportedException{
        return (Passport) super.clone();
    }

    @Override
    public String toString(){
        return passportNumber;
    }

}
