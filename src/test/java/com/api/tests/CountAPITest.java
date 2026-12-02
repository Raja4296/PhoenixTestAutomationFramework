package com.api.tests;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import static com.api.constant.Role.*;
import static com.api.utils.SpecUtil.*;

public class CountAPITest {

	@Test(description = "Verify if Count API is giving correct response", groups= {"api", "regression","smoke"})
	public void verifyCountAPIResponse(){
		
		given()
		.spec(requestSpecWithAuth(FD))
		.when()
		.get("dashboard/count")
		.then()
		.log().all().and()
		.spec(responseSpec_OK())
		.body("message", equalTo("Success"))
		.body("data", notNullValue())
		.body("data.size()", equalTo(3))
		.body("data.count", everyItem(greaterThanOrEqualTo(0)))
		.body("data.label", everyItem(notNullValue()))
		.body(matchesJsonSchemaInClasspath("response-schema/CountAPIEResponseSchema.json"))
		.body("data.key", containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"));
	}
	
	@Test(description = "Verify if count API is giving correct status code for invalid token", groups= {"api", "negative","regression","smoke"})
	public void countAPITest_missingAuthToken() {
		given()
		.spec(requestSpec())
		.when().get("dashboard/count")
		.then()
		.spec(responseSpec_TEXT(401));
	}
}