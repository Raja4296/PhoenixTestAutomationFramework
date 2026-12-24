package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.CustomerAddressDBModel;

import io.qameta.allure.Step;

public class CustomerAddressDao {
	
	private static final Logger LOGGER = LogManager.getLogger(CustomerAddressDao.class);

	private static final String CUSTOMER_ADDRESS_QUERY = """
					Select id,
			flat_number,
			apartment_name,
			street_name,
			landmark,
			area,
			pincode,
			country,
			state from tr_customer_address where id=?
					""";

	private CustomerAddressDao() {

	}

	@Step("Retrieving the customer address data from the database for specific customer address ID")
	public static CustomerAddressDBModel getCustomerAddressData(int customerAddressId) {
		CustomerAddressDBModel customerAddressModel = null;
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			LOGGER.info("Getting the connection from the Database manager");
			
			conn = DatabaseManager.getConnection();
			LOGGER.info("Executing the SQL Query {}", CUSTOMER_ADDRESS_QUERY);
			
			ps = conn.prepareStatement(CUSTOMER_ADDRESS_QUERY);
			ps.setInt(1, customerAddressId);
			rs = ps.executeQuery();
			while (rs.next()) {
				customerAddressModel = new CustomerAddressDBModel(rs.getInt("id"), rs.getString("flat_number"),
						rs.getString("apartment_name"), rs.getString("street_name"), rs.getString("landmark"),
						rs.getString("area"), rs.getInt("pincode"), rs.getString("country"), rs.getString("state"));
			}
		} catch (SQLException e) {
			LOGGER.error("Cannot convert the result set to the customerAddressModel bean",e);
			e.printStackTrace();
		}
		return customerAddressModel;
	}
}