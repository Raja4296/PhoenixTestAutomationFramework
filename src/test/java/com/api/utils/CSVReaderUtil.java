package com.api.utils;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import io.qameta.allure.Step;

public class CSVReaderUtil {
	
	private static final Logger LOGGER = LogManager.getLogger(CSVReaderUtil.class);
	
	private CSVReaderUtil() {
		
	}
	
	@Step("Loading the test data from the CSV file")
	public static <T> Iterator<T> loadCSV(String pathOfCsvFile, Class<T> bean) {
		LOGGER.info("Loading the CSV file from the path {}", pathOfCsvFile);
		InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(pathOfCsvFile);
		InputStreamReader isr = new InputStreamReader(is);
		CSVReader csvReader = new CSVReader(isr);
		
		LOGGER.info("Converting the CSV to the Bean class {}", bean);
		CsvToBean<T> csvToBean = new CsvToBeanBuilder(csvReader)
				.withType(bean)
				.withIgnoreEmptyLine(true)
				.build();
		
		List<T> list= csvToBean.parse();
		return list.iterator();
	}
}