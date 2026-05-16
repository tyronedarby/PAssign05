/**
* File: PAssign05.java
* Class: CSCI 1302
* Author: Tyrone Darby
* Created on: Mar 21, 2026
* Last Modified: Mar 21, 2026
* Description: a Java program that mimics the framework for a car rating system, similar to J.D. Power or Kelley Blue Book.
*/

import java.util.ArrayList;

public class PAssign05 {

	public static void main(String[] args) {
		// Create ArrayList of vehicles
		ArrayList<Vehicle> vehicles = new ArrayList<>();
		
		// Create vehicle objects
		Vehicle c1 = new Car("Ford", "Expedition", 2020, 8);
		c1.addReview("Big, spacious, and handy, the Expedition is a workhorse but falls short of more appealing rivals.");
		
		Vehicle c2 = new Car("Toyota", "Camry", 2019, 5);
		
		Vehicle c3 = new Car("Mazda", "MX5", 2018, 2);
		c3.addReview("A more characterful four-cylinder makes one of our favorites even better.");
		
		Vehicle t1 = new Truck("Ford", "F-150", 2016, 10400);
		t1.addReview("Turns out there is a replacement for displacement.");
		
		Vehicle t2 = new Truck("Dodge", "Ram 1500", 2020, 7730);
		t2.addReview("When only a pickup truck will do, the Ram 1500 is the one to choose.");
		
		// Add vehicle objects to array list
		vehicles.add(c1);
		vehicles.add(c2);
		vehicles.add(c3);
		vehicles.add(t1);
		vehicles.add(t2);
		
		// Print all vehicle objects
		System.out.println("All Vehicles:");
		for(Vehicle allVehicle : vehicles) {
			System.out.println(allVehicle);
		}
	}
	
	
}

// Create interface for reviewable
interface Reviewable {
	
	public void addReview(String reviewText);
}


abstract class Vehicle implements Reviewable{
	private String make, model, review, type;
	private int year;
	
	/** Default/no-arg constructor */
	protected Vehicle() {
		setMake("");
		setModel("");
		setYear(2000);
		setType("undefined");
		setReview("No review.");
	}
	
	/** Convenience constructor */
	protected Vehicle(String make, String model, int year) {
		this();
		setMake(make);
		setModel(model);
		setYear(year);
	}
	
	public abstract String getDetailedInfo();
	
	@Override
	public String toString() {
		return String.format("%d %s %s", year, make, model);
	}
	
	// Getters and Setters
	public String getMake() {
		return make;
	}
	
	public void setMake(String make) {
		this.make = make;
	}
	
	public String getModel() {
		return model;
	}
	
	public void setModel(String model) {
		this.model = model;
	}
	
	public String getReview() {
		return review;
	}
	
	public void setReview(String review) {
		this.review = review;
	}
	
	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}
	
	public int getYear() {
		return year;
	}
	
	public void setYear(int year) {
		this.year = year;
	}
}

class Car extends Vehicle{
	private int seatingCapacity;
	
	/** Default/no-arg constructor */
	public Car() {
		super();
		setType("Car");
	}
	
	/** Convenience constructor */
	public Car(String make, String model, int year, int seatingCapacity) {
		super(make, model, year);
		setSeatingCapacity(seatingCapacity);
		setType("Car");
	}
	
	// Getters and Setters
	public int getSeatingCapacity() {
		return seatingCapacity;
	}

	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}

	@Override
	public void addReview(String reviewText) {
		setReview(reviewText);
		
	}

	@Override
	public String getDetailedInfo() {
		return super.toString() + String.format(" (%s)\nSeating Capacity: %d people\n%s\n",getType(), getSeatingCapacity(), getReview());
	}
	
	@Override
	public String toString() {
		return getDetailedInfo();
	}
	
}

class Truck extends Vehicle{
	private double maxTowWeight;
	
	/** Default/no-arg constructor */
	public Truck() {
		super();
		setType("Truck");
	}
	
	/** Convenience constructor */
	public Truck(String make, String model, int year, double maxTowWeight) {
		super(make, model, year);
		setMaxTowWeight(maxTowWeight);
		setType("Truck");
	}
	
	// Getters and Setters
	public double getMaxTowWeight() {
		return maxTowWeight;
	}

	public void setMaxTowWeight(double maxTowWeight) {
		this.maxTowWeight = maxTowWeight;
	}

	@Override
	public void addReview(String reviewText) {
		setReview(reviewText);
		
	}

	@Override
	public String getDetailedInfo() {
		return super.toString() + String.format(" (%s)\nMax Tow Weight: %,.2f lbs\n%s\n", getType(), getMaxTowWeight(), getReview());
	}
	
	@Override
	public String toString() {
		return getDetailedInfo();
	}
	
}