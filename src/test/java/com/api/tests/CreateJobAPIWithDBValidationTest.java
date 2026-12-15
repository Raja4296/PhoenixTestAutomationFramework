package com.api.tests;

import static com.api.constant.Role.FD;
import static com.api.utils.DateTimeUtil.getTimeWithDaysAgo;
import static com.api.utils.SpecUtil.requestSpecWithAuth;
import static com.api.utils.SpecUtil.responseSpec_OK;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.constant.Model;
import com.api.constant.OEM;
import com.api.constant.Platform;
import com.api.constant.Problem;
import com.api.constant.Product;
import com.api.constant.Role;
import com.api.constant.ServiceLocation;
import com.api.constant.Warranty_Status;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import com.api.services.JobService;
import com.database.dao.CustomerAddressDao;
import com.database.dao.CustomerDao;
import com.database.dao.CustomerProductDao;
import com.database.dao.JobHeadDao;
import com.database.dao.MapJobProblemDao;
import com.database.model.CustomerAddressDBModel;
import com.database.model.CustomerDBModel;
import com.database.model.CustomerProductDBModel;
import com.database.model.JobHeadDBModel;
import com.database.model.MapJobProblemDBModel;

import io.restassured.response.Response;

public class CreateJobAPIWithDBValidationTest {
	private JobService jobService;
	private CreateJobPayload createJobPayload;
	private Customer customer;
	private CustomerAddress customer_address;
	private CustomerProduct customer_product;
	private Problems problems;
	@BeforeMethod(description = "creating create job api request payload and initializing Job service")
	public void setup() {
		customer = new Customer("Rajapandi", "R", "9994017067", "", "rajapandi@gmail.com", "");
		customer_address = new CustomerAddress("24", "home", "vignesh nagar", "adyar", "adyar", 600020, "india", "Tamilnadu");
		customer_product = new CustomerProduct(getTimeWithDaysAgo(10), "84469967556433", "84469967556433", "84469967556433", getTimeWithDaysAgo(10), Product.NEXUS_2.getCode(), Model.NEXUS_2_BLUE.getCode());
		problems = new Problems(Problem.SMARTPHONE_IS_RUNNING_SLOW.getCode(), "Battery issue");
		List<Problems> problemsList = new ArrayList<Problems>();
		problemsList.add(problems);
		createJobPayload = new CreateJobPayload(ServiceLocation.SERVICE_LOCATION_A.getCode(), Platform.FRONT_DESK.getCode(), Warranty_Status.IN_WARRANTY.getCode(), OEM.GOOGLE.getCode(), customer, customer_address, customer_product, problemsList);
		jobService = new JobService();
	}
	
	@Test(description = "Verify if Create job API is able to create inwarranty jobs", groups= {"api", "regression","smoke"})
	public void createJobAPITest() {
		Response response = jobService.createJob(Role.FD, createJobPayload)
		.then()
		.spec(responseSpec_OK())
		.body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseScheme.json")).and()
		.body("message", equalTo("Job created successfully. "))
		.body("data.mst_service_location_id",equalTo(1))
		.body("data.job_number",startsWith("JOB_"))
		.extract().response();
		
		int customer_ID = response.then().extract().body().jsonPath().getInt("data.tr_customer_id");
		int product_ID = response.then().extract().body().jsonPath().getInt("data.tr_customer_product_id");
		
		CustomerDBModel customerModelData= CustomerDao.getCustomerInfo(customer_ID);
		Assert.assertEquals(customer.first_name(), customerModelData.getFirst_name());
		Assert.assertEquals(customer.last_name(), customerModelData.getLast_name());
		Assert.assertEquals(customer.mobile_number(), customerModelData.getMobile_number());
		Assert.assertEquals(customer.mobile_number_alt(), customerModelData.getMobile_number_alt());
		Assert.assertEquals(customer.email_id(), customerModelData.getEmail_id());
		Assert.assertEquals(customer.email_id_alt(), customerModelData.getEmail_id_alt());
		
		CustomerAddressDBModel customerAddressDBData= CustomerAddressDao.getCustomerAddressData(customerModelData.getTr_customer_address_id());
		Assert.assertEquals(customerAddressDBData.getFlat_number(), customer_address.flat_number());
		Assert.assertEquals(customerAddressDBData.getApartment_name(), customer_address.apartment_name());
		Assert.assertEquals(customerAddressDBData.getStreet_name(), customer_address.street_name());
		Assert.assertEquals(customerAddressDBData.getLandmark(), customer_address.landmark());
		Assert.assertEquals(customerAddressDBData.getArea(), customer_address.area());
		Assert.assertEquals(customerAddressDBData.getPincode(), customer_address.pincode());
		Assert.assertEquals(customerAddressDBData.getCountry(), customer_address.country());
		Assert.assertEquals(customerAddressDBData.getState(), customer_address.state());
		
		int tr_job_head_id = response.then().extract().body().jsonPath().getInt("data.id");
		MapJobProblemDBModel mapJobProblemDBModel = MapJobProblemDao.getProblemDetails(tr_job_head_id);
		Assert.assertEquals(mapJobProblemDBModel.getMst_problem_id(), createJobPayload.problems().get(0).id());
		Assert.assertEquals(mapJobProblemDBModel.getRemark(), createJobPayload.problems().get(0).remark());
		
		JobHeadDBModel jobHeadDBData = JobHeadDao.getDataFromJobHead(customer_ID);
		Assert.assertEquals(jobHeadDBData.getMst_oem_id(), createJobPayload.mst_oem_id());
		Assert.assertEquals(jobHeadDBData.getMst_platform_id(), createJobPayload.mst_platform_id());
		Assert.assertEquals(jobHeadDBData.getMst_service_location_id(), createJobPayload.mst_service_location_id());
		Assert.assertEquals(jobHeadDBData.getMst_warrenty_status_id(), createJobPayload.mst_warrenty_status_id());
	
		CustomerProductDBModel customerProductDBData = CustomerProductDao.getProductInfo(product_ID);
		Assert.assertEquals(customerProductDBData.getMst_model_id(), customer_product.mst_model_id());
		Assert.assertEquals(customerProductDBData.getDop(), customer_product.dop());
		Assert.assertEquals(customerProductDBData.getPopurl(), customer_product.popurl());
		Assert.assertEquals(customerProductDBData.getImei2(), customer_product.imei2());
		Assert.assertEquals(customerProductDBData.getImei1(), customer_product.imei1());
		Assert.assertEquals(customerProductDBData.getSerial_number(), customer_product.serial_number());
		
	}
}