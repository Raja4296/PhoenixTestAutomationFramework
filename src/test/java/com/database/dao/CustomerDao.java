package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.CustomerDBModel;

import io.qameta.allure.Step;

public class CustomerDao {
	
	private static final Logger LOGGER = LogManager.getLogger(CustomerAddressDao.class);

	private static final String CUSTOMER_DETIAL_QUERY = """
			Select * from tr_customer where id=?
			""";
	
	private CustomerDao() {
		
	}

	@Step("Retrieving the customer information data from the database for specific customer ID")
	public static CustomerDBModel getCustomerInfo(int customerID) {
		Connection conn;
		CustomerDBModel customerDBModel = null;
		PreparedStatement prepareStatement = null;
		ResultSet resultSet = null;
		try {
			LOGGER.info("Getting the connection from the Database manager");
			conn = DatabaseManager.getConnection();
			prepareStatement = conn.prepareStatement(CUSTOMER_DETIAL_QUERY);
			prepareStatement.setInt(1, customerID);
			LOGGER.info("Executing the SQL Query {}", CUSTOMER_DETIAL_QUERY);
			resultSet = prepareStatement.executeQuery();
			while (resultSet.next()) {
				customerDBModel = new CustomerDBModel(resultSet.getInt("id"),resultSet.getString("first_name"),
						resultSet.getString("last_name"), resultSet.getString("mobile_number"),
						resultSet.getString("mobile_number_alt"), resultSet.getString("email_id"),
						resultSet.getString("email_id_alt"),resultSet.getInt("tr_customer_address_id"));
			}
		} catch (SQLException e) {
			LOGGER.error("Cannot convert the result set to the customerDBModel bean",e);
			e.printStackTrace();
		}
		return customerDBModel;
	}
}