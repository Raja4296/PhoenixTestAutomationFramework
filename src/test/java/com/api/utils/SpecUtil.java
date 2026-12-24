package com.api.utils;

import org.hamcrest.Matchers;

import com.api.constant.Role;
import com.api.filters.SensitiveDataFilter;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecUtil {

	
	//GET--DEL
	@Step("Setting up the Base URI, Content type as Application/JSON and Attaching the sensitive data filter")
	public static RequestSpecification requestSpec() {
		RequestSpecification requestSpec = new RequestSpecBuilder()
		.setBaseUri(ConfigManager.getProperty("BASE_URI"))
		.setContentType(ContentType.JSON)
		.setAccept(ContentType.JSON)
		.addFilter(new SensitiveDataFilter())
		.addFilter(new AllureRestAssured())
		.build();
		return requestSpec;
	}
	
	@Step("Setting up the Base URI, Content type as Application/JSON and Attaching the sensitive data filter")
	public static RequestSpecification requestSpecWithAuth(Role role) {
		RequestSpecification requestSpec = new RequestSpecBuilder()
		.setBaseUri(ConfigManager.getProperty("BASE_URI"))
		.setContentType(ContentType.JSON)
		.setAccept(ContentType.JSON)
		.addHeader("Authorization", AuthTokenProvider.getToken(role))
		.addFilter(new SensitiveDataFilter())
		.addFilter(new AllureRestAssured())
		.build();
		return requestSpec;
	}
	
	@Step("Setting up the Base URI, Content type as Application/JSON and Attaching the sensitive data filter for a role")
	public static RequestSpecification requestSpecWithAuth(Role role,Object payload) {
		RequestSpecification requestSpec = new RequestSpecBuilder()
		.setBaseUri(ConfigManager.getProperty("BASE_URI"))
		.setContentType(ContentType.JSON)
		.setAccept(ContentType.JSON)
		.addHeader("Authorization", AuthTokenProvider.getToken(role))
		.setBody(payload)
		.addFilter(new SensitiveDataFilter())
		.addFilter(new AllureRestAssured())
		.build();
		return requestSpec;
	}
	
	
	//POST---PUT---PATCH
	@Step("Setting up the Base URI, Content type as Application/JSON and Attaching the sensitive data filter for a role and attaching payload")
	public static RequestSpecification requestSpec(Object userCreds) {
		RequestSpecification requestSpec = new RequestSpecBuilder()
		.setBaseUri(ConfigManager.getProperty("BASE_URI"))
		.setContentType(ContentType.JSON)
		.setAccept(ContentType.JSON)
		.setBody(userCreds)
		.addFilter(new SensitiveDataFilter())
		.addFilter(new AllureRestAssured())
		.build();
		return requestSpec;
	}
	
	@Step("Expecting the response to have content type as Application/JSON, Status 200 and response time less than 1000 ms")
	public static ResponseSpecification responseSpec_OK() {
		ResponseSpecification responseSpec = new ResponseSpecBuilder()
				.expectContentType(ContentType.JSON)
				.expectStatusCode(200)
				.expectResponseTime(Matchers.lessThan(1000L))
				.build();
		return responseSpec;
	}
	
	@Step("Expecting the response to have content type as Application/JSON and response time less than 1000 ms and status code")
	public static ResponseSpecification responseSpec_JSON(int statusCode) {
		ResponseSpecification responseSpec = new ResponseSpecBuilder()
				.expectContentType(ContentType.JSON)
				.expectStatusCode(401)
				.expectResponseTime(Matchers.lessThan(1000L))
				.build();
		return responseSpec;
	}
	
	@Step("Expecting the response to have content type as Text and response time less than 1000 ms and status code")
	public static ResponseSpecification responseSpec_TEXT(int statusCode) {
		ResponseSpecification responseSpec = new ResponseSpecBuilder()
				.expectStatusCode(401)
				.expectResponseTime(Matchers.lessThan(1000L))
				.build();
		return responseSpec;
	}
	
	
}
