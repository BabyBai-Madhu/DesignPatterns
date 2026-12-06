package com.example.DesignPatterns;


//factory design pattern using interface type ref
//Factory decides which object to create.
public interface Vehicle {
    void drive();
}


class Car implements Vehicle {
    public void drive() {
        System.out.println("Driving Car");
    }
}

class Bike implements Vehicle {
    public void drive() {
        System.out.println("Riding Bike");
    }
}



class VehicleFactory {

    public static Vehicle getVehicle(String type) {

        if (type.equalsIgnoreCase("CAR")) {
            return new Car();
        }

        if (type.equalsIgnoreCase("BIKE")) {
            return new Bike();
        }

        throw new IllegalArgumentException("Invalid vehicle type");
    }
}


 class Main {

    public static void main(String[] args) {

        Vehicle vehicle = VehicleFactory.getVehicle("CAR");
        vehicle.drive();
    }
}