package com.api.services;

import static com.api.constant.Role.FD;

import static com.api.utils.SpecUtil.*;
import static io.restassured.RestAssured.given;

import com.api.constant.Role;
import com.api.utils.SpecUtil;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class DashboardService {
	
	private static final String COUNT_ENDPOINT = "/dashboard/count";
	
	public Response count(Role role) {
		Response response = given()
		.spec(requestSpecWithAuth(role))
		.when()
		.get(COUNT_ENDPOINT);
		
		return response;
	}
	
	public Response countWithNoAuth() {
		Response response = given()
		.spec(requestSpec())
		.when()
		.get(COUNT_ENDPOINT);
		
		return response;
	}

}
