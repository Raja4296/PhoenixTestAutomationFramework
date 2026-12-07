package com.database.dao;

import java.util.ArrayList;
import java.util.List;

import com.api.request.model.CreateJobPayload;
import com.api.utils.CreateJobBeanMapper;
import com.dataproviders.api.bean.CreateJobBean;

public class DaoDemoRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<CreateJobBean> createJobBeanList = CreateJobPayloadDataDao.getCreateJobpayloadData();
		List<CreateJobPayload> jobPayloadList = new ArrayList<CreateJobPayload>();
		for(CreateJobBean jobBean:createJobBeanList) {
			CreateJobPayload payload = CreateJobBeanMapper.mapper(jobBean);
			jobPayloadList.add(payload);
		}
		
		for(CreateJobPayload payload:jobPayloadList) {
			System.out.println(payload);
		}
	}

}
