package com.api.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import com.github.javafaker.Faker;

import io.qameta.allure.Step;

public class FakerDataGenerator {

	private static Faker faker = new Faker(new Locale("en-IND"));
	private final static String COUNTRY = "India";
	private final static Random RANDOM = new Random();
	private final static int MST_SERVICE_LOCATION_ID = 0;
	private final static int MST_PLATFORM_ID = 2;
	private final static int MST_WARRENTY_STATUS_ID = 1;
	private final static int MST_OEM_ID = 1;
	private final static int PRODUCT_ID = 1;
	private final static int MST_MODEL_ID = 1;
	private final static int validProblemsId[] = {1,2,3,4,5,6,7,8,9,10,11,12,15,16,17,19,20,22,24,26,27,28,29};
	
	private static final Logger LOGGER = LogManager.getLogger(FakerDataGenerator.class);
	
	private FakerDataGenerator() {
		
	}
	
	@Step("Generating fake create Job data")
	public static CreateJobPayload generateFakeCreateJobData() {
		LOGGER.info("Generating fake payload for create job");
		Customer customer =  generateFakeCustomerData();
		CustomerAddress customerAddress = generateFakeCustomerAddressData();
		CustomerProduct customerProduct = generateFakeCustomerProductData();
		List<Problems> problemsList = generateFakeProblemsData();
		CreateJobPayload createJobPayload = new CreateJobPayload(MST_SERVICE_LOCATION_ID, MST_PLATFORM_ID, MST_WARRENTY_STATUS_ID, MST_OEM_ID, customer, customerAddress, customerProduct, problemsList);
		
		return createJobPayload;
	}
	
	@Step("Generating fake create Job data with the count")
	public static Iterator<CreateJobPayload> generateFakeCreateJobData(int count) {
		LOGGER.info("Generating fake {} payload for create job", count);
		List<CreateJobPayload> createJobPayloadList = new ArrayList<CreateJobPayload>();
		for(int i=0; i<count; i++) {
		Customer customer =  generateFakeCustomerData();
		CustomerAddress customerAddress = generateFakeCustomerAddressData();
		CustomerProduct customerProduct = generateFakeCustomerProductData();
		List<Problems> problemsList = generateFakeProblemsData();
		CreateJobPayload createJobPayload = new CreateJobPayload(MST_SERVICE_LOCATION_ID, MST_PLATFORM_ID, MST_WARRENTY_STATUS_ID, MST_OEM_ID, customer, customerAddress, customerProduct, problemsList);
		createJobPayloadList.add(createJobPayload);
		}
		return createJobPayloadList.iterator();
	}

	@Step("Generating fake problems list")
	private static List<Problems> generateFakeProblemsData() {
		LOGGER.info("Generating fake payload for ProblemsData");
		int randomCount = RANDOM.nextInt(3)+1;
		List<Problems> problemList = new ArrayList<Problems>();
		String fakeSentence;
		int randomIndex;
		Problems problems;
		
		for(int i=1; i<=randomCount; i++) {
		fakeSentence = faker.lorem().sentence(4);
		randomIndex = RANDOM.nextInt(validProblemsId.length);
		problems = new Problems(validProblemsId[randomIndex], fakeSentence);
		problemList.add(problems);
		}
		return problemList;
	}

	@Step("Generating fake customer product data")
	private static CustomerProduct generateFakeCustomerProductData() {
		LOGGER.info("Generating fake payload for Customer product data");
		String dop = DateTimeUtil.getTimeWithDaysAgo(10);
		String imeiNumber = faker.numerify("##############");
		String popurl = faker.internet().url();
		
		CustomerProduct customerProduct = new CustomerProduct(dop, imeiNumber, imeiNumber, imeiNumber, popurl, PRODUCT_ID,
				MST_MODEL_ID);
		return customerProduct;
	}
	
	@Step("Generating fake customer address data")
	private static CustomerAddress generateFakeCustomerAddressData() {
		LOGGER.info("Generating fake payload for Customer address data");
		String flat_number = faker.numerify("P.No.###");
		String apartment_name = faker.address().streetName();
		String street_name = faker.address().streetName();
		String landmark = faker.address().streetName();
		String area = faker.address().streetName();
		String code = faker.numerify("6#####");
		int pincode = Integer.parseInt(code);
		String state = faker.address().state();
		
		CustomerAddress customerAddress = new CustomerAddress(flat_number, apartment_name, street_name, landmark, area,
				pincode, COUNTRY, state);
		return customerAddress;
	}

	@Step("Generating fake customer data")
	private static Customer generateFakeCustomerData() {
		LOGGER.info("Generating fake payload for Customer data");
		String first_name=faker.name().firstName();
		String last_name=faker.name().lastName();
		String mobile_number = faker.numerify("97########");
		String mobile_number_alt = faker.numerify("78########");
		String email_id = faker.internet().emailAddress();
		String email_id_alt = faker.internet().emailAddress();
		
		Customer customer = new Customer(first_name, last_name, mobile_number, mobile_number_alt,
		email_id, email_id_alt);
		return customer;
	}
}
