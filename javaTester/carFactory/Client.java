package carFactory;

public class Client {

	public static void main(String[] args) {
		Car car = CarFactory.getCarType(CarType.HONDA);
		car.viewCar();
		car.driveCar();
		System.out.println(car.getCarName());
		
		car = CarFactory.getCarType(CarType.HUYNDAI);
		car.viewCar();
		car.driveCar();
		car.getCarName();
		System.out.println(car.getCarName());
		
		car = CarFactory.getCarType(CarType.TOYOTA);
		car.viewCar();
		car.driveCar();
		car.getCarName();
		System.out.println(car.getCarName());
		
	}

}
