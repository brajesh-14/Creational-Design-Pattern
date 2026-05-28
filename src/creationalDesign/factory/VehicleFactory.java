package creationalDesign.factory;


/*
* Main Method
   ↓
Calls VehicleFactory.getVehicle("car")
   ↓
Factory checks type
   ↓
Creates Car object
   ↓
Returns Car object as Vehicle
   ↓
v1.start()
* */
public class VehicleFactory {

    public static Vehicle getVehicle(String type){

        if(type == null){
            throw new IllegalArgumentException("Invalid Vehicle Type");
        }
        if(type.equalsIgnoreCase("car")){
            return new Car();

        } else if(type.equalsIgnoreCase("bike")){
            return new Bike();

        } else if (type.equalsIgnoreCase("truck")) {
            return new Truck();
        }
        return null;
    }

    public static void main(String[] args) {
        Vehicle v1 = VehicleFactory.getVehicle("car");
        v1.start();
        Vehicle v2 = VehicleFactory.getVehicle("Truck");
        v2.start();
    }
}
