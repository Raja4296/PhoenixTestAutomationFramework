package com.api.tests;

import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.request.model.Search;
import com.api.services.JobService;
import com.api.utils.SpecUtil;
@Listeners(com.listeners.APITestListener.class)
public class SearchAPITest {

	private JobService jobService;
	private Search searchPayload;
	private static final String JOB_NUMBER="JOB_521680";
	
	@BeforeTest(description="Initializing the Job service and creating the Job payload")
	public void setup() {
		jobService = new JobService();
		searchPayload = new Search(JOB_NUMBER);
	}
	
	@Test(description = "Verify if Search API is working", groups= {"api", "smoke","e2e"})
	public void searchAPITest() {
		jobService.searchJob(Role.FD,searchPayload)
		.then()
		.spec(SpecUtil.responseSpec_OK())
		.body("message", equalTo("Success"))
		.log().all();
	}
}
