package com.database.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.dataproviders.api.bean.CreateJobBean;

import io.qameta.allure.Step;

public class CreateJobPayloadDataDao {
	private static final Logger LOGGER = LogManager.getLogger(CreateJobPayloadDataDao.class);
	
	private static final String SQL_QUERY = """
			Select first_name,
			last_name,
			mobile_number,
			mobile_number_alt,
			email_id,
			email_id_alt,
			flat_number,
			apartment_name,
			street_name,
			landmark,
			area,
			pincode,
			country,
			state,
			serial_number,
			imei1,
			imei2,
			popurl,
			dop,
			mst_model_id,
			mst_service_location_id,
			mst_platform_id,
			mst_warrenty_status_id,
			mst_oem_id,
			mst_problem_id,
			remark

				from tr_customer
				inner join tr_customer_address
				on tr_customer.tr_customer_address_id=
				tr_customer_address.id
				inner join tr_customer_product
				on tr_customer.id=
				tr_customer_product.tr_customer_id
				inner join tr_job_head
				on tr_customer.id=
				tr_job_head.tr_customer_id
				inner join map_job_problem
				on map_job_problem.tr_job_head_id=
				tr_job_head.id 
				limit 5;
				""";
	private CreateJobPayloadDataDao() {
		
	}
	
	@Step("Retrieving the create job payload data from the database")
	public static List<CreateJobBean> getCreateJobpayloadData() {
		Connection conn = null;
		Statement statement = null;
		ResultSet resSet = null;
		List<CreateJobBean> beanList = new ArrayList<CreateJobBean>();
		try {
			LOGGER.info("Getting the connection from the Database Manager");
			conn = DatabaseManager.getConnection();
			statement = conn.createStatement();
			resSet = statement.executeQuery(SQL_QUERY);
			
			while(resSet.next()) {
				CreateJobBean jobBean = new CreateJobBean();
				jobBean.setMst_service_location_id(resSet.getString("mst_service_location_id"));
				jobBean.setMst_platform_id(resSet.getString("mst_platform_id"));
				jobBean.setMst_warrenty_status_id(resSet.getString("mst_warrenty_status_id"));
				jobBean.setMst_oem_id("1");
				jobBean.setCustomer__first_name(resSet.getString("first_name"));
				jobBean.setCustomer__last_name(resSet.getString("last_name"));
				jobBean.setCustomer__mobile_number(resSet.getString("mobile_number"));
				jobBean.setCustomer__mobile_number_alt(resSet.getString("mobile_number_alt"));
				jobBean.setCustomer__email_id(resSet.getString("email_id"));
				jobBean.setCustomer__email_id_alt(resSet.getString("email_id_alt"));
				jobBean.setCustomer_address__flat_number(resSet.getString("flat_number"));
				jobBean.setCustomer_address__apartment_name(resSet.getString("apartment_name"));
				jobBean.setCustomer_address__street_name(resSet.getString("street_name"));
				jobBean.setCustomer_address__landmark(resSet.getString("landmark"));
				jobBean.setCustomer_address__area(resSet.getString("area"));
				jobBean.setCustomer_address__pincode(resSet.getString("pincode"));
				jobBean.setCustomer_address__country(resSet.getString("country"));
				jobBean.setCustomer_address__state(resSet.getString("state"));
				jobBean.setCustomer_product__serial_number(resSet.getString("serial_number"));
				jobBean.setCustomer_product__imei1(resSet.getString("imei1"));
				jobBean.setCustomer_product__imei2(resSet.getString("imei2"));
				jobBean.setCustomer_product__popurl(resSet.getString("popurl"));
				jobBean.setCustomer_product__dop(resSet.getString("dop"));
				jobBean.setCustomer_product__mst_model_id("1");
				jobBean.setProblems__id(resSet.getString("mst_problem_id"));
				jobBean.setProblems__remark(resSet.getString("remark"));
				jobBean.setCustomer_product__product_id("1");
				beanList.add(jobBean);
	
			}
		} catch (SQLException e) {
			LOGGER.info("Cannot convert the result set to the bean",e);
			e.printStackTrace();
		}
		return beanList;
	}
	
}