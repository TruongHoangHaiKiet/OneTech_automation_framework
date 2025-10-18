package javaBasic;

import javaOOP.Topic_14_Method;
import javaOOP.Topic_14_Variable_Property;

public class Topic_14_Testing{

	public static void main(String[] args) {
		Topic_14_Variable_Property firstTest = new Topic_14_Variable_Property();
		firstTest.studentAddress = "Tien Giang";
		
		System.out.println(Topic_14_Variable_Property.studentAddress);
		Topic_14_Variable_Property.studentAddress = "Ha Noi";
		System.out.println(Topic_14_Variable_Property.studentAddress);
		
		Topic_14_Method.showCarColor();
	}

}
