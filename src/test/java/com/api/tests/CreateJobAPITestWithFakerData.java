package com.api.tests;

import static com.api.constant.Role.FD;
import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.utils.FakerDataGenerator;
import com.database.dao.CustomerAddressDao;
import com.database.dao.CustomerDao;
import com.database.dao.JobHeadDao;
import com.database.dao.MapJobProblemDao;
import com.database.model.CustomerAddressDBModel;
import com.database.model.CustomerDBModel;
import com.database.model.JobHeadDBModel;
import com.database.model.MapJobProblemDBModel;

public class CreateJobAPITestWithFakerData {
	
	CreateJobPayload createJobPayload;
	
	@BeforeMethod(description = "creating create job api request payload")
	public void setup() {
		createJobPayload = FakerDataGenerator.generateFakeCreateJobData();
		}
	
	@Test(description = "Verify if Create job API is able to create imwarranty jobs", groups= {"api", "regression","smoke"})
	public void createJobAPITest() {
		
		int customerId=given()
		.spec(requestSpecWithAuth(FD,createJobPayload))
		.when()
		.post("job/create")
		.then()
		.spec(responseSpec_OK())
		.body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseScheme.json")).and()
		.body("message", equalTo("Job created successfully. "))
		.body("data.mst_service_location_id",equalTo(1))
		.body("data.job_number",startsWith("JOB_"))
		.extract().body().jsonPath().getInt("data.tr_customer_id");
		
		Customer expectedCustomerData = createJobPayload.customer();
		CustomerDBModel actualCustomerData = CustomerDao.getCustomerInfo(customerId);
		Assert.assertEquals(expectedCustomerData.first_name(), actualCustomerData.getFirst_name());
		Assert.assertEquals(expectedCustomerData.last_name(), actualCustomerData.getLast_name());
		Assert.assertEquals(expectedCustomerData.mobile_number(), actualCustomerData.getMobile_number());
		Assert.assertEquals(expectedCustomerData.mobile_number_alt(), actualCustomerData.getMobile_number_alt());
		Assert.assertEquals(expectedCustomerData.email_id(), actualCustomerData.getEmail_id());
		Assert.assertEquals(expectedCustomerData.email_id_alt(), actualCustomerData.getEmail_id_alt());
		
		CustomerAddressDBModel customerAddressDBData= CustomerAddressDao.getCustomerAddressData(actualCustomerData.getTr_customer_address_id());
		Assert.assertEquals(customerAddressDBData.getFlat_number(), createJobPayload.customer_address().flat_number());
		Assert.assertEquals(customerAddressDBData.getApartment_name(), createJobPayload.customer_address().apartment_name());
		Assert.assertEquals(customerAddressDBData.getStreet_name(), createJobPayload.customer_address().street_name());
		Assert.assertEquals(customerAddressDBData.getLandmark(), createJobPayload.customer_address().landmark());
		Assert.assertEquals(customerAddressDBData.getArea(), createJobPayload.customer_address().area());
		Assert.assertEquals(customerAddressDBData.getPincode(), createJobPayload.customer_address().pincode());
		Assert.assertEquals(customerAddressDBData.getCountry(), createJobPayload.customer_address().country());
		Assert.assertEquals(customerAddressDBData.getState(), createJobPayload.customer_address().state());
		
		JobHeadDBModel jobHeadDBData = JobHeadDao.getDataFromJobHead(customerId);
		Assert.assertEquals(jobHeadDBData.getMst_oem_id(), createJobPayload.mst_oem_id());
		Assert.assertEquals(jobHeadDBData.getMst_platform_id(), createJobPayload.mst_platform_id());
		Assert.assertEquals(jobHeadDBData.getMst_service_location_id(), createJobPayload.mst_service_location_id());
		Assert.assertEquals(jobHeadDBData.getMst_warrenty_status_id(), createJobPayload.mst_warrenty_status_id());
	
	}
}