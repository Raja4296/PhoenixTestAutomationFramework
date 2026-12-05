package com.api.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import com.github.javafaker.Faker;

public class FakerDemo2 {
	
	private final static String COUNTRY = "India";

	public static void main(String[] args) {
		Faker faker = new Faker(new Locale("en-IND"));
		
		String first_name=faker.name().firstName();
		String last_name=faker.name().lastName();
		String mobile_number = faker.numerify("97########");
		String mobile_number_alt = faker.numerify("78########");
		String email_id = faker.internet().emailAddress();
		String email_id_alt = faker.internet().emailAddress();
		
		Customer customer = new Customer(first_name, last_name, mobile_number, mobile_number_alt,
		email_id, email_id_alt);
		System.out.println(customer);
		
		String flat_number = faker.numerify("P.No.###");
		String apartment_name = faker.address().streetName();
		String street_name = faker.address().streetName();
		String landmark = faker.address().streetName();
		String area = faker.address().streetName();
		String code = faker.numerify("6#####");
		int pincode = Integer.parseInt(code);
		String state = faker.address().state();
		
		CustomerAddress customerAddress = new CustomerAddress(flat_number, apartment_name, street_name, landmark, area,
				pincode, COUNTRY, state);
		
		System.out.println(customerAddress);
		
		String dop = DateTimeUtil.getTimeWithDaysAgo(10);
		String imeiNumber = faker.numerify("##############");
		String popurl = faker.internet().url();
		
		CustomerProduct customerProduct = new CustomerProduct(dop, imeiNumber, imeiNumber, imeiNumber, popurl, 1,
				1);
		System.out.println(customerProduct);
		
		String sentence = faker.lorem().sentence(8);
		
		
		//iwant to generate a random number between 1 to 27
		Random random = new Random();
		int problemNumber = random.nextInt(26)+1;
		
		Problems problems = new Problems(problemNumber, sentence);
		System.out.println(problems);
		
		List<Problems> problemList = new ArrayList<Problems>();
		problemList.add(problems);
		
		CreateJobPayload createJobPayload = new CreateJobPayload(0, 2, 1, 
				1, customer, customerAddress, customerProduct, problemList);	
		System.out.println(createJobPayload);
	}
}
