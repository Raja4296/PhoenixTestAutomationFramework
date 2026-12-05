package com.api.tests;

import static com.api.constant.Role.FD;
import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.model.CreateJobPayload;
import com.api.utils.FakerDataGenerator;

public class CreateJobAPITestWithFakerData {
	
	CreateJobPayload createJobPayload;
	
	@BeforeMethod(description = "creating create job api request payload")
	public void setup() {
		
		createJobPayload = FakerDataGenerator.generateFakeCreateJobData();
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