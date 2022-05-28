package carNonFactory;

public class Client {

	public static void main(String[] args) {
		
		// Muốn action đến Honda Car phải khởi tạo nó lên
		Honda honda = new Honda();
		honda.viewCar();
		honda.driveCar();
		
		// Muốn action đến Huyndai Car phải khởi tạo nó lên
		Huyndai huyndai = new Huyndai();
		huyndai.viewCar();
		huyndai.driveCar();
		
		// Muốn action đến Toyota Car phải khởi tạo nó lên
		Toyota toyota = new Toyota();
		toyota.viewCar();
		toyota.driveCar();
	}

}
