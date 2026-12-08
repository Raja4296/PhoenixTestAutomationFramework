package com.database.dao;

import java.sql.SQLException;

import com.database.model.CustomerAddressDBModel;
import com.database.model.CustomerProductDBModel;

public class DemoDAORunner {
public static void main(String[] args) throws SQLException {
	CustomerProductDBModel customerAddressData = CustomerProductDao.getProductInfo(520458);
	System.out.println(customerAddressData);
}
}
