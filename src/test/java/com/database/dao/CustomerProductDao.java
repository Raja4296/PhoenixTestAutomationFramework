package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.database.DatabaseManager;
import com.database.model.CustomerProductDBModel;

import io.qameta.allure.Step;

public class CustomerProductDao {

	private static final Logger LOGGER = LogManager.getLogger(CustomerAddressDao.class);
	
	private static final String CUSTOMER_PRODUCT_QUERY = """
			Select * from tr_customer_product where id= ?
			""";
	
	private CustomerProductDao(){
		
	}
	
	@Step("Retrieving the customer product information data from the database for specific product ID")
	public static CustomerProductDBModel getProductInfo(int cusProductId) {
		Connection conn;
		CustomerProductDBModel customerProductDBModel = null ;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			LOGGER.info("Getting the connection from the Database manager");
			conn = DatabaseManager.getConnection();
			
			ps = conn.prepareStatement(CUSTOMER_PRODUCT_QUERY);
			ps.setInt(1,cusProductId);
			LOGGER.info("Executing the SQL Query {}", CUSTOMER_PRODUCT_QUERY);
			rs = ps.executeQuery();
			while(rs.next()) {
				customerProductDBModel = new CustomerProductDBModel(rs.getInt("id"),rs.getInt("tr_customer_id"),
						rs.getInt("mst_model_id"),rs.getString("dop"),rs.getString("popurl"),rs.getString("imei2"),rs.getString("imei1"),
						rs.getString("serial_number"));
				
			}
		} catch (SQLException e) {
			LOGGER.error("Cannot convert the result set to the customerProductDBModel bean",e);
			e.printStackTrace();
		}
		return customerProductDBModel;
	}
}
