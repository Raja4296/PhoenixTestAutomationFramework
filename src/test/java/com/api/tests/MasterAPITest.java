package com.api.tests;

import static com.api.utils.SpecUtil.responseSpec_OK;
import static com.api.utils.SpecUtil.responseSpec_TEXT;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.services.MasterService;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
@Listeners(com.listeners.APITestListener.class)
@Epic("Job Management")
@Feature("Master API")
public class MasterAPITest {
	

	private MasterService masterService;
	
	@BeforeTest(description = "Initializing the dashboard service")
	public void setUp() {
		masterService= new MasterService();
	}

	@Story("Master API should bring OEM details, problem type, warranty status")
	@Description("Verify if Master API is giving correct response")
	@Severity(SeverityLevel.BLOCKER)
	@Test(description = "Verify if Master API is giving correct response", groups= {"api", "regression","smoke"})
	public void verifyMasterAPIResponse() {
		masterService.master(Role.FD)
		.then()
		.log().all()
		.spec(responseSpec_OK())
		.body("$", hasKey("message"))
		.body("message", equalTo("Success"))
		.body("data", notNullValue())
		.body("data", hasKey("mst_oem"))
		.body("data.mst_oem.id", everyItem(notNullValue()))
		.body("data.mst_action_status.size()", equalTo(16))
		.body(matchesJsonSchemaInClasspath("response-schema/MasterAPIResponseSchema.json"));
	}
	
	@Test(description = "Verify if Master API is giving correct status code for invalid token", groups= {"api", "negative","regression","smoke"})
	public void invalidTokenMasterAPItest() {
		masterService.masterWithoutAuth()
		.then()
		.and().spec(responseSpec_TEXT(401));
	}
}