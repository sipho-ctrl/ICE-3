/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicleproject;

// Vehicle.java
public class Vehicle {
    // private fields (information hiding)
    private String brand;
    private int speed;

    // constructor
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // method move
    public void move() {
        System.out.println("Vehicle is moving");
    }

    // final method fuelType
    public final void fuelType() {
        System.out.println("Uses fuel");
    }

    // getters (no setters, since not asked for)
    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }
}

