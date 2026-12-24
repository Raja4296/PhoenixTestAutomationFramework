package com.api.tests;

import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.services.UserService;

@Listeners(com.listeners.APITestListener.class)
public class UserDetailsAPITest {
	
	private UserService userService;
	
	@BeforeTest(description = "Initializing the User service")
	public void setUp() {
		userService= new UserService();
	}

	@Test(description = "Verify if the userdetails API response is shown correctly", groups = {"api","regression","smoke"})
	public void UserDetailAPITest() throws IOException {
		userService.userDetails(Role.FD)
		.then().spec(responseSpec_OK())
		.and()
		.body(matchesJsonSchemaInClasspath("response-schema/UserDetailsResponseSchema.json"));
	}
}