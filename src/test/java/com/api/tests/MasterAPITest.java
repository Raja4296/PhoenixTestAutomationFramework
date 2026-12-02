package com.api.tests;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import static com.api.constant.Role.*;
import static com.api.utils.SpecUtil.*;

public class MasterAPITest {

	@Test(description = "Verify if Master API is giving correct response", groups= {"api", "regression","smoke"})
	public void verifyMasterAPIResponse() {
		given()
		.spec(requestSpecWithAuth(FD))
		.when().post("master")
		.then()
		.log().all()
		.spec(responseSpec_OK())
		.body("$", hasKey("message"))
		.body("message", equalTo("Success"))
		.body("data", notNullValue())
		.body("data", hasKey("mst_oem"))
		.body("data.mst_oem.id", everyItem(notNullValue()))
		.body("data.mst_action_status.size()", equalTo(16))
		.body(matchesJsonSchemaInClasspath("response-schema/MasterAPIResponseSchema.json"));
	}
	
	@Test(description = "Verify if Master API is giving correct status code for invalid token", groups= {"api", "negative","regression","smoke"})
	public void invalidTokenMasterAPItest() {
		given()
		.spec(requestSpec())
		.when().post("master")
		.then()
		.and().spec(responseSpec_TEXT(401));
	}
}