package com.api.tests.datadriven;

import static com.api.constant.Role.FD;
import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.request.model.CreateJobPayload;
import com.api.services.JobService;

public class CreateJobDBDataDrivenAPITest {
	
	private JobService jobService;
	
	@BeforeMethod(description = "Initializing Job service")
	public void setup() {
		jobService = new JobService();
	}
	
	@Test(description = "Verify if Create job API is able to create imwarranty jobs", groups= {"api", "regression","smoke","DB"},
			dataProviderClass = com.dataproviders.DataProvidersUtil.class, dataProvider = "CreateJobAPIDBDataProvider")
	public void createJobAPITest(CreateJobPayload createJobPayload) {
		
		jobService.createJob(Role.FD, createJobPayload)
		.then()
		.spec(responseSpec_OK())
		.body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseScheme.json")).and()
		.body("message", equalTo("Job created successfully. "))
		.body("data.mst_service_location_id",equalTo(1))
		.body("data.job_number",startsWith("JOB_"));
	}
}