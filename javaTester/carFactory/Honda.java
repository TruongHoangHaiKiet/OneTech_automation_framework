package carFactory;

public class Honda implements Car {

	@Override
	public void viewCar() {
		System.out.println("Viewing Honda Car");
	}

	public void driveCar() {
		System.out.println("Driving Honda Car");
	}
	
	public String getCarName() {
		return "Honda";
	}
}
