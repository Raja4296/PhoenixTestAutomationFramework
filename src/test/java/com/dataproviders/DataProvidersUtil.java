package com.dataproviders;

import java.util.ArrayList;

import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.api.request.model.CreateJobPayload;
import com.api.utils.CSVReaderUtil;
import com.api.utils.CreateJobBeanMapper;
import com.api.utils.FakerDataGenerator;
import com.database.dao.CreateJobPayloadDataDao;
import com.dataproviders.api.bean.CreateJobBean;
import com.dataproviders.api.bean.UserBean;

public class DataProvidersUtil {
	
	@DataProvider(name = "LoginAPIDataProvider", parallel=true)
	public static Iterator<UserBean> loginAPIDataProvider() {
		return CSVReaderUtil.loadCSV("testData/LoginCreds.csv", UserBean.class);
	}
	
	@DataProvider(name = "CreateJobAPIDataProvider", parallel=true)
	public static Iterator<CreateJobPayload> createJobDataProvider() {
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
		Iterator<CreateJobPayload> fakeCreateJobData = FakerDataGenerator.generateFakeCreateJobData(count);
		return fakeCreateJobData;
		
	}
	
	@DataProvider(name = "CreateJobAPIDBDataProvider", parallel=true)
	public static Iterator<CreateJobPayload> createJobAPIDBDataProvider() {
		List<CreateJobBean> createJobBeanList = CreateJobPayloadDataDao.getCreateJobpayloadData();
		List<CreateJobPayload> jobPayloadList = new ArrayList<CreateJobPayload>();
		for(CreateJobBean jobBean:createJobBeanList) {
			CreateJobPayload payload = CreateJobBeanMapper.mapper(jobBean);
			jobPayloadList.add(payload);
		}
		
		return jobPayloadList.iterator();
		
	}
}