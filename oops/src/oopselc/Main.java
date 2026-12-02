package oopselc;

import java.util.*;

public class Main {
	public static void main(String[] args) {

		String carModel = IO.readln().trim();

		double capacity = Double.parseDouble(IO.readln().trim());

		double currentFuel = Double.parseDouble(IO.readln().trim());

		double consumption = Double.parseDouble(IO.readln().trim());

		double diatance = Double.parseDouble(IO.readln().trim());

		Car c = new Car(carModel, capacity, currentFuel, consumption);
		c.printCarDetrails();

	}
}

class FuelTank {
	private double capacity;
	private double currentFuel;
	private double consumption;

	public FuelTank(double capacity, double currentFuel, double consumption) {

		this.capacity = capacity;

		this.currentFuel = currentFuel;

		this.consumption = consumption;

	}


	public double getCapacity() {
		return capacity;
	}

	public double getCurrentFuel() {
		return currentFuel;
	}

	public double getConsumption() {
		return consumption;
	}

	public double calculatePossibleDistance() {
		return currentFuel * consumption;
	}


}

class Car {
	private String carModel;
	private FuelTank fuelTank;

	public Car(String carModel, double capacity, double currentFuel, double consumption) {
		this.carModel = carModel;
		this.fuelTank = new FuelTank(capacity, currentFuel, consumption);
	}

	public void printCarDetrails() {
		IO.println("Car Model: " + carModel);
		IO.println("Fuel Capacity :" + fuelTank.getCapacity());
	}

}
