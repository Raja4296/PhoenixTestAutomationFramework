package com.api.tests;

import static com.api.constant.Role.FD;
import static com.api.utils.DateTimeUtil.getTimeWithDaysAgo;
import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.constant.Model;
import com.api.constant.OEM;
import com.api.constant.Platform;
import com.api.constant.Problem;
import com.api.constant.Product;
import com.api.constant.ServiceLocation;
import com.api.constant.Warranty_Status;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import com.api.utils.DateTimeUtil;
import com.github.javafaker.Faker;

public class CreateJobAPITest2 {
	
	CreateJobPayload createJobPayload;
	private final static String COUNTRY = "India";
	
	@BeforeMethod(description = "creating create job api request payload")
	public void setup() {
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
		
		createJobPayload = new CreateJobPayload(0, 2, 1, 
				1, customer, customerAddress, customerProduct, problemList);
		}
	
	@Test(description = "Verify if Create job API is able to create imwarranty jobs", groups= {"api", "regression","smoke"})
	public void createJobAPITest() {
		
		
		given()
		.spec(requestSpecWithAuth(FD,createJobPayload))
		.when()
		.post("job/create")
		.then()
		.spec(responseSpec_OK())
		.body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseScheme.json")).and()
		.body("message", equalTo("Job created successfully. "))
		.body("data.mst_service_location_id",equalTo(1))
		.body("data.job_number",startsWith("JOB_"));
	}
}