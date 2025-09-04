/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehicleproject;

// Car.java
public class Car extends Vehicle {
    // private field
    private String model;

    // constructor (calls superclass constructor)
    public Car(String brand, int speed, String model) {
        super(brand, speed); // call to Vehicle constructor
        this.model = model;
    }

    // override move
    @Override
    public void move() {
        System.out.println("Car is driving");
    }

    // call fuelType inside a new method
    public void carFuel() {
        System.out.print("Car fuel check: ");
        super.fuelType(); // call superclass final method
    }

    // getter for model
    public String getModel() {
        return model;
    }
}
