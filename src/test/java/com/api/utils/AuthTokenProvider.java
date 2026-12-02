package com.api.utils;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import static  org.hamcrest.Matchers.*;
import com.api.constant.Role;
import com.api.request.model.UserCredentials;

import static com.api.constant.Role.*;

import io.restassured.http.ContentType;

public class AuthTokenProvider {
	
	private AuthTokenProvider() {
		
	}

	public static String getToken(Role role) {
		
		UserCredentials userCreds = null;
		if(role == FD) {
			userCreds= new UserCredentials("iamfd", "password");
		}
		else if(role == SUP) {
			userCreds=new UserCredentials("iamsup", "password");
		}
		else if(role == ENG) {
			userCreds= new UserCredentials("iameng", "password");
		}
		else if(role == QC) {
			userCreds= new UserCredentials("iamqc", "password");
		}
		
		String token = given()
		.baseUri(ConfigManager.getProperty("BASE_URI"))
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON).body(userCreds).when().post("login").then()
		.log().ifValidationFails().body("message", equalTo("Success")).extract().body().jsonPath().getString("data.token");
		
		return token;
	}

}
