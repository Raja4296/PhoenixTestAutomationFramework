package com.dataproviders;

import java.util.ArrayList;

import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import com.api.request.model.CreateJobPayload;
import com.api.utils.CSVReaderUtil;
import com.api.utils.CreateJobBeanMapper;
import com.api.utils.FakerDataGenerator;
import com.database.dao.CreateJobPayloadDataDao;
import com.database.dao.MapJobProblemDao;
import com.dataproviders.api.bean.CreateJobBean;
import com.dataproviders.api.bean.UserBean;

public class DataProvidersUtil {
	private static final Logger LOGGER = LogManager.getLogger(DataProvidersUtil.class);
	
	@DataProvider(name = "LoginAPIDataProvider", parallel=true)
	public static Iterator<UserBean> loginAPIDataProvider() {
		LOGGER.info("Loading data from the CSV Fule testData/LoginCreds.csv");
		return CSVReaderUtil.loadCSV("testData/LoginCreds.csv", UserBean.class);
	}
	
	@DataProvider(name = "CreateJobAPIDataProvider", parallel=true)
	public static Iterator<CreateJobPayload> createJobDataProvider() {
		LOGGER.info("Loading data from the CSV Fule testData/CreateJobData.csv");
		Iterator<CreateJobBean> createJobIterator = CSVReaderUtil.loadCSV("testData/CreateJobData.csv", CreateJobBean.class);
		
		List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
		CreateJobBean tempBean;
		CreateJobPayload tempPayload;
		while(createJobIterator.hasNext()) {
			tempBean = createJobIterator.next();
			tempPayload = CreateJobBeanMapper.mapper(tempBean);
			payloadList.add(tempPayload);
		}
		return payloadList.iterator();
	}
	
	@DataProvider(name = "CreateJobAPIFakerDataProvider", parallel=true)
	public static Iterator<CreateJobPayload> createJobAPIFakerDataProvider() {
		
		String fakerCount = System.getProperty("fakerCount","5");
		int count = Integer.parseInt(fakerCount);
		LOGGER.info("Generating fake create job data with the faker count {}",fakerCount);
		
		Iterator<CreateJobPayload> fakeCreateJobData = FakerDataGenerator.generateFakeCreateJobData(count);
		return fakeCreateJobData;
	}
	
	@DataProvider(name = "CreateJobAPIDBDataProvider", parallel=true)
	public static Iterator<CreateJobPayload> createJobAPIDBDataProvider() {
		LOGGER.info("Loading data from the database for create job payload");
		
		List<CreateJobBean> createJobBeanList = CreateJobPayloadDataDao.getCreateJobpayloadData();
		List<CreateJobPayload> jobPayloadList = new ArrayList<CreateJobPayload>();
		for(CreateJobBean jobBean:createJobBeanList) {
			CreateJobPayload payload = CreateJobBeanMapper.mapper(jobBean);
			jobPayloadList.add(payload);
		}
		
		return jobPayloadList.iterator();
		
	}
}