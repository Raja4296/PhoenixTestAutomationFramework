package com.api.tests;
import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.model.UserCredentials;
import static com.api.utils.SpecUtil.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class LoginAPITest {
	private UserCredentials creds;
	
	@BeforeMethod(description = "Create the payload for the login API")
	public void setup() {
		creds = new UserCredentials("iamfd", "password");
	}

	@Test(description = "Verify if login API is working for FD user", groups= {"api", "regression","smoke"})
	public void loginAPITest() throws IOException {
		given()
		.spec(requestSpec(creds))
		.when()
		.post("login")
		.then()
		.log().all()
		.spec(responseSpec_OK())
		.and()
		.body("message", equalTo("Success"))
		.and()
		.body(matchesJsonSchemaInClasspath("response-schema/LoginResponseSchemaFD.json"));
	}
}
