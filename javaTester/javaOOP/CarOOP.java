package javaOOP;

public class CarOOP {
	// Thuộc tính
		private String carCompany;
		private String carType;
		private String fuelType;
		private float mileAge;
		private double carPrice;
	
	protected CarOOP(String carCompany, String carType, String fuelType, float mileAge, double carPrice) {
		this.carCompany = carCompany;
		this.carType = carType;
		this.fuelType = fuelType;
		this.mileAge = mileAge;
		this.carPrice = carPrice;
	}

	protected String getCarCompany() {
		return carCompany;
	}

	protected void setCarCompany(String carCompany) {
		this.carCompany = carCompany;
	}

	protected String getCarType() {
		return carType;
	}

	protected void setCarType(String carType) {
		this.carType = carType;
	}

	protected String getFuelType() {
		return fuelType;
	}

	protected void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	protected float getMileAge() {
		return mileAge;
	}

	protected void setMileAge(float mileAge) {
		this.mileAge = mileAge;
	}

	protected double getCarPrice() {
		return carPrice;
	}

	protected void setCarPrice(double carPrice) {
		this.carPrice = carPrice;
	}

	protected void showCarInfor() {
		System.out.println("Car company= " + getCarCompany());
		System.out.println("Car type= " + getCarType());
		System.out.println("Car fuel type= " + getFuelType());
		System.out.println("Car mile age = " + getMileAge());
		System.out.println("Car car price= " + getCarPrice());
	}

	public static void main(String[] args) {
		CarOOP honda = new CarOOP("Honda", "City", "Petrol", 150f, 30000d);
		honda.showCarInfor();

		CarOOP huyndai = new CarOOP("Huyndai", "Camry", "Diesel", 200f, 60000d);
		huyndai.showCarInfor();

	}

}
