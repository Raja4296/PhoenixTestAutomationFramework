package com.api.tests;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.utils.SpecUtil;

import static com.api.constant.Role.*;
import static com.api.utils.AuthTokenProvider.*;
import static com.api.utils.ConfigManager.*;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class MasterAPITest {

	@Test
	public void verifyMasterAPIResponse() {
		given()
		.spec(SpecUtil.requestSpecWithAuth(Role.FD))
		.when().post("master")
		.then()
		.log().all()
		.spec(SpecUtil.responseSpec_OK())
		.body("$", hasKey("message"))
		.body("message", equalTo("Success"))
		.body("data", notNullValue())
		.body("data", hasKey("mst_oem"))
		.body("data.mst_oem.id", everyItem(notNullValue()))
		.body("data.mst_action_status.size()", equalTo(16))
		.body(matchesJsonSchemaInClasspath("response-schema/MasterAPIResponseSchema.json"));
	}
	
	@Test
	public void invalidTokenMasterAPItest() {
		given()
		.spec(SpecUtil.requestSpec())
		.when().post("master")
		.then()
		.and().spec(SpecUtil.responseSpec_TEXT(401));
	}
}