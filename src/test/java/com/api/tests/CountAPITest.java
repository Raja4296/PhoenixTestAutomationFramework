package com.api.tests;

import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;
import static com.api.constant.Role.*;
import static com.api.utils.AuthTokenProvider.*;
import static com.api.utils.ConfigManager.*;
import static io.restassured.http.ContentType.*;
import io.restassured.http.Header;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static io.restassured.RestAssured.*;
import java.io.IOException;

public class CountAPITest {
	
	Header authToken = new Header("Authorization",getToken(FD));

	@Test
	public void verifyCountAPIResponse(){
		
		given()
		.baseUri(getProperty("BASE_URI"))
		.header(authToken)
		.log().uri()
		.log().method()
		.log().headers()
		.when().get("dashboard/count")
		.then()
		.log().all().and()
		.statusCode(200)
		.body("message", equalTo("Success"))
		.time(lessThan(1000L))
		.body("data", notNullValue())
		.body("data.size()", equalTo(3))
		.body("data.count", everyItem(greaterThanOrEqualTo(0)))
		.body("data.label", everyItem(notNullValue()))
		.body(matchesJsonSchemaInClasspath("response-schema/CountAPIEResponseSchema.json"))
		.body("data.key", containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"));
	}
	
	@Test
	public void countAPITest_missingAuthToken() {
		given()
		.baseUri(getProperty("BASE_URI"))
		.contentType(JSON)
		.accept(JSON)
		.log().uri()
		.log().method()
		.log().headers()
		.when().get("dashboard/count")
		.then()
		.log().all()
		.statusCode(401);
	}
}