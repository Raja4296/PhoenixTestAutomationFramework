package com.api.tests.datadriven;

import static com.api.constant.Role.FD;
import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

import org.testng.annotations.Test;

import com.api.request.model.CreateJobPayload;

public class CreateJobFakeDataDrivenAPITest {
	
	@Test(description = "Verify if Create job API is able to create imwarranty jobs", groups= {"api", "regression","smoke","faker"},
			dataProviderClass = com.dataproviders.DataProvidersUtil.class, dataProvider = "CreateJobAPIFakerDataProvider")
	public void createJobAPITest(CreateJobPayload createJobPayload) {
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