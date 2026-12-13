package com.api.utils;

import static com.api.constant.Role.ENG;
import static com.api.constant.Role.FD;
import static com.api.constant.Role.QC;
import static com.api.constant.Role.SUP;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.api.constant.Role;
import com.api.request.model.UserCredentials;

import io.restassured.http.ContentType;

public class AuthTokenProvider {
	
	private static Map<Role,String> tokenCache = new ConcurrentHashMap<Role,String>();
	
	private AuthTokenProvider() {
		
	}

	public static String getToken(Role role) {
		
		if(tokenCache.containsKey(role)) {
			return tokenCache.get(role);
		}
		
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
		
		tokenCache.put(role, token);
		return token;
	}

}
