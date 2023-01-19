package fakerData;

import com.github.javafaker.Faker;

public class Faker_API {

	public static void main(String[] args) {
		// Basic Info
		Faker faker = new Faker();
		System.out.println(faker.address().cityName());
		System.out.println(faker.address().firstName());
		System.out.println(faker.address().lastName());
		System.out.println(faker.address().state());
		System.out.println(faker.address().zipCode());
		
		System.out.println(faker.business().creditCardType());
		System.out.println(faker.business().creditCardNumber());
		System.out.println(faker.business().creditCardExpiry());
		
		System.out.println(faker.internet().emailAddress());
		System.out.println(faker.internet().password());
		System.out.println(faker.internet().password(10, 15));
		
		System.out.println(faker.name().firstName());
		System.out.println(faker.name().lastName());
		System.out.println(faker.name().fullName());
		
	}

}
