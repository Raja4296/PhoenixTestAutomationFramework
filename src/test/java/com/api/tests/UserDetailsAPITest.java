package com.api.tests;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.testng.annotations.Test;

import static com.api.constant.Role.*;
import static com.api.utils.SpecUtil.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class UserDetailsAPITest {

	@Test(description = "Verify if the userdetails API response is shown correctly", groups = {"api","regression","smoke"})
	public void UserDetailAPITest() throws IOException {
		given().spec(requestSpecWithAuth(FD))
		.when()
		.get("userDetails")
		.then().spec(responseSpec_OK())
		.and()
		.body(matchesJsonSchemaInClasspath("response-schema/UserDetailsResponseSchema.json"));
	}
}