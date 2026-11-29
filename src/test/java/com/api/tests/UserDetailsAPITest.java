package com.api.tests;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.*;

import java.io.IOException;

import org.testng.annotations.Test;

import static com.api.constant.Role.*;

import static com.api.utils.AuthTokenProvider.*;

import static com.api.utils.ConfigManager.*;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsAPITest {

	@Test
	public void UserDetailAPITest() throws IOException {

		Header authHeader = new Header("Authorization", getToken(FD));

		given().baseUri(getProperty("BASE_URI")).and().header(authHeader).and().accept(ContentType.JSON).when()
				.get("userDetails").then().statusCode(200).time(lessThan(2000L)).and().body(JsonSchemaValidator
						.matchesJsonSchemaInClasspath("response-schema/UserDetailsResponseSchema.json"));
	}
}