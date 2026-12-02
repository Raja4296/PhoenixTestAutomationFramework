package com.api.tests;

import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.pojo.CreateJobPayload;
import com.api.pojo.Customer;
import com.api.pojo.CustomerAddress;
import com.api.pojo.CustomerProduct;
import com.api.pojo.Problems;
import com.api.utils.SpecUtil;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

import static io.restassured.RestAssured.*;

public class CreateJobAPITest {
	
	
	@Test
	public void createJobAPITest() {
		
		Customer customer = new Customer("Rajapandi", "R", "9994017067", "", "rajapandi@gmail.com", "");
		CustomerAddress customer_address = new CustomerAddress("24", "home", "vignesh nagar", "adyar", "adyar", 600020, "india", "Tamilnadu");
		CustomerProduct customer_product = new CustomerProduct("2021-06-15T18:30:00.000Z", "58015467817799", "58015467817799", "58015467817799", "2021-06-15T18:30:00.000Z", 1, 2);
		Problems problems = new Problems(1, "Battery issue");
		List<Problems> problemsList = new ArrayList<Problems>();
		problemsList.add(problems);
		CreateJobPayload createJobPayload = new CreateJobPayload(0, 2, 1, 1, customer, customer_address, customer_product, problemsList);

		
		given()
		.spec(SpecUtil.requestSpecWithAuth(Role.FD,createJobPayload))
		.when()
		.post("job/create")
		.then()
		.spec(SpecUtil.responseSpec_OK())
		.body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseScheme.json")).and()
		.body("message", equalTo("Job created successfully. "))
		.body("data.mst_service_location_id",equalTo(1))
		.body("data.job_number",startsWith("JOB_"));
	}
}
