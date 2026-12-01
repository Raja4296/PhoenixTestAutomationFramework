package com.api.tests;

import static com.api.constant.Role.FD;
import static com.api.utils.AuthTokenProvider.getToken;
import static com.api.utils.ConfigManager.getProperty;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.utils.SpecUtil;

import io.restassured.http.Header;

public class CountAPITest {

	@Test
	public void verifyCountAPIResponse(){
		
		given()
		.spec(SpecUtil.requestSpecWithAuth(Role.FD))
		.when()
		.get("dashboard/count")
		.then()
		.log().all().and()
		.spec(SpecUtil.responseSpec_OK())
		.body("message", equalTo("Success"))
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
		.spec(SpecUtil.requestSpec())
		.when().get("dashboard/count")
		.then()
		.spec(SpecUtil.responseSpec_TEXT(401));
	}
}