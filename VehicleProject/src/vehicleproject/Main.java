/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicleproject;

// Main.java
public class Main {
    public static void main(String[] args) {
        // create Car object
        Car myCar = new Car("Toyota", 120, "Corolla");

        // call methods
        myCar.move();       // overridden method
        myCar.carFuel();    // calls Vehicle fuelType

        // access fields through getters
        System.out.println("Brand: " + myCar.getBrand());
        System.out.println("Speed: " + myCar.getSpeed() + " km/h");
        System.out.println("Model: " + myCar.getModel());
    }
}
