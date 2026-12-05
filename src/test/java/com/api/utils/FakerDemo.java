package com.api.utils;

import java.util.Locale;

import com.github.javafaker.Faker;

public class FakerDemo {

	public static void main(String[] args) {
		Faker faker = new Faker(new Locale("en-IND"));
		String firstName = faker.name().firstName();
		String lastName = faker.name().lastName();
		System.out.println(firstName +" "+ lastName);
		
		String buildingNumber = faker.address().buildingNumber();
		System.out.println(faker.address().streetAddress());
		System.out.println(buildingNumber);
	}
}