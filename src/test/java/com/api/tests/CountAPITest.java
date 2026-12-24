package com.api.tests;

import static com.api.utils.SpecUtil.responseSpec_OK;
import static com.api.utils.SpecUtil.responseSpec_TEXT;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.services.DashboardService;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

@Listeners(com.listeners.APITestListener.class)
@Epic("Job Management")
@Feature("Job Details")
public class CountAPITest {
	
	private DashboardService dashboardService;
	
	@BeforeTest(description = "Initializing the dashboard service")
	public void setUp() {
		dashboardService= new DashboardService();
	}

	@Story("Job Count details is shown correctly")
	@Description("Verifying if count API is giving correct response")
	@Severity(SeverityLevel.CRITICAL)
	@Test(description = "Verify if Count API is giving correct response", groups= {"api", "regression","smoke"})
	public void verifyCountAPIResponse(){
		dashboardService.count(Role.FD)
		.then()
		.log().all().and()
		.spec(responseSpec_OK())
		.body("message", equalTo("Success"))
		.body("data", notNullValue())
		.body("data.size()", equalTo(3))
		.body("data.count", everyItem(greaterThanOrEqualTo(0)))
		.body("data.label", everyItem(notNullValue()))
		.body(matchesJsonSchemaInClasspath("response-schema/CountAPIEResponseSchema.json"))
		.body("data.key", containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"));
	}
	
	@Test(description = "Verify if count API is giving correct status code for invalid token", groups= {"api", "negative","regression","smoke"})
	public void countAPITest_missingAuthToken() {
		dashboardService.countWithNoAuth()
		.then()
		.spec(responseSpec_TEXT(401));
	}
}