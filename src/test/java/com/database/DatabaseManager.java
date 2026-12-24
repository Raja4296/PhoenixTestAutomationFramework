package com.database;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.api.utils.ConfigManager;
import com.api.utils.EnvUtil;
import com.api.utils.VaultDBConfig;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import io.qameta.allure.Step;

public class DatabaseManager {
	
	private static final Logger LOGGER = LogManager.getLogger(DatabaseManager.class);
	
	private static boolean isVaultUp=true;
	private static final String DB_URL = loadSecret("DB_URL");
	private static final String DB_USERNAME = loadSecret("DB_USERNAME");
	private static final String DB_PASSWORD = loadSecret("DB_PASSWORD");
	
	private static final String MAXIMUM_POOL_SIZE = ConfigManager.getProperty("MAXIMUM_POOL_SIZE");
	private static final String MINIMUM_IDLE = ConfigManager.getProperty("MINIMUM_IDLE");
	private static final String CONNECTION_TIMEOUT = ConfigManager.getProperty("CONNECTION_TIMEOUT");
	private static final String IDLE_TIMEOUT = ConfigManager.getProperty("IDLE_TIMEOUT");
	private static final String MAX_LIFETIME_IN_MINS = ConfigManager.getProperty("MAX_LIFETIME_IN_MINS");
	private static final String HIKARI_POOL_NAME = ConfigManager.getProperty("HIKARI_POOL_NAME");

	private static HikariConfig hikariConfig;
	private volatile static HikariDataSource hikariDs;
	private static Connection conn;

	@Step("Initializing the data base connection pool")
	private static void initializePool() {
		if (hikariDs == null) {
			LOGGER.info("Database connection is not avaialable... Creating HikariDataSource");
			synchronized (DatabaseManager.class) {
				if (hikariDs == null) {
					hikariConfig = new HikariConfig();
					hikariConfig.setJdbcUrl(DB_URL);
					hikariConfig.setUsername(DB_USERNAME);
					hikariConfig.setPassword(DB_PASSWORD);
					hikariConfig.setMaximumPoolSize(Integer.parseInt(MAXIMUM_POOL_SIZE));
					hikariConfig.setMinimumIdle(Integer.parseInt(MINIMUM_IDLE));
					hikariConfig.setConnectionTimeout(Integer.parseInt(CONNECTION_TIMEOUT) * 1000);
					hikariConfig.setIdleTimeout(Integer.parseInt(IDLE_TIMEOUT) * 1000);
					hikariConfig.setMaxLifetime(Integer.parseInt(MAX_LIFETIME_IN_MINS) * 60 * 1000);
					hikariConfig.setPoolName(HIKARI_POOL_NAME);
					hikariDs = new HikariDataSource(hikariConfig);
					LOGGER.info("Hikari Datasource created!!!");
				}
			}
		}
	}

	@Step("Getting the data base connection")
	public static Connection getConnection() throws SQLException {
		if (hikariDs == null) {
			LOGGER.info("Initializing the Database connection using HikariCP");
			initializePool();
		} else if (hikariDs.isClosed()) {
			LOGGER.info("HIKARI DATA SOURCE IS CLOSED");
			throw new SQLException("HIKARI DATA SOURCE IS CLOSED");
		}
		conn = hikariDs.getConnection();
		return conn;
	}
	
	@Step("Loading the DB Secrets ")
	public static String loadSecret(String key) {
		String value=null;
		if(isVaultUp) {
		value = VaultDBConfig.getVaultSecret(key);
		if(value == null) {
			LOGGER.error("Vault is down!! or Some issue with vault!!");
			isVaultUp=false;
		}else {
			LOGGER.error("READING VALUE FOR KEY {} FROM VAULT....",key);
			return value;
		}
		}
		LOGGER.info("Reading value from ENV...");
		value=EnvUtil.getValue(key);
		return value;
	}
	
}