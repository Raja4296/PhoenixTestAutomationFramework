package com.api.tests;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import java.io.IOException;

import org.testng.annotations.Test;

import com.api.request.model.UserCredentials;
import com.api.utils.SpecUtil;

import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPITest {

	@Test
	public void loginAPITest() throws IOException {
			
		UserCredentials creds = new UserCredentials("iamfd", "password");
		
		given()
		.spec(SpecUtil.requestSpec(creds))
		.when()
		.post("login")
		.then()
		.log().all()
		.spec(SpecUtil.responseSpec_OK())
		.and()
		.body("message", equalTo("Success"))
		.and()
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/LoginResponseSchemaFD.json"));
	}
}
