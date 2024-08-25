package javaOOP.abstraction;

public class Dog implements IAnimal, ICity{
	
	// Không mang ra để sử dụng được
	// Phải viết lại mới sử dụng được
	// Khác knowledge của kế thừa (extents)

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setName(String name) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getAddress() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setAddress() {
		// TODO Auto-generated method stub
		
	}

}
