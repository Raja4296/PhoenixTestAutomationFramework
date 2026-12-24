package com.api.tests;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static com.api.constant.Role.*;
import com.api.request.model.Detail;
import com.api.services.DashboardService;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import static com.api.utils.SpecUtil.*;

@Listeners(com.listeners.APITestListener.class)
@Epic("Job Management")
@Feature("Job Details")
public class DetailsAPITest {
	
	private DashboardService dashboardService;
	private Detail detailPayload;
	
	@BeforeMethod(description = "Initializing Dashboard service and Creating details payload")
	public void setup() {
		detailPayload = new Detail("created_today");
		dashboardService = new DashboardService();
	}
	
	@Story("Job Details is shown correctly for FD")
	@Description("Verify is Details API is working")
	@Severity(SeverityLevel.CRITICAL)
	@Test(description = "Verify is Details API is working", groups = {"api","smoke","e2e"})
	public void detailsAPITest() {
		dashboardService.details(FD, detailPayload)
		.then()
		.spec(responseSpec_OK())
		.body("message", equalTo("Success"))
		.log().all();
	}

}
