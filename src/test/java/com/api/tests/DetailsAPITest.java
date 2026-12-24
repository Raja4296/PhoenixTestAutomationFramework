package com.api.tests;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static com.api.constant.Role.*;
import com.api.request.model.Detail;
import com.api.services.DashboardService;
import static com.api.utils.SpecUtil.*;
@Listeners(com.listeners.APITestListener.class)
public class DetailsAPITest {
	
	private DashboardService dashboardService;
	private Detail detailPayload;
	
	@BeforeMethod(description = "Initializing Dashboard service and Creating details payload")
	public void setup() {
		detailPayload = new Detail("created_today");
		dashboardService = new DashboardService();
	}
	
	@Test(description = "Verify is details API is working", groups = {"api","smoke","e2e"})
	public void detailsAPITest() {
		dashboardService.details(FD, detailPayload)
		.then()
		.spec(responseSpec_OK())
		.body("message", equalTo("Success"))
		.log().all();
	}

}
