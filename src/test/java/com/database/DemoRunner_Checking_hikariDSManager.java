package com.database;

import java.sql.Connection;
import java.sql.SQLException;

public class DemoRunner_Checking_hikariDSManager {

	public static void main(String[] args) {
		Connection connection = null;
		try {
			connection = DatabaseManager.getConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(connection);
	}
}
