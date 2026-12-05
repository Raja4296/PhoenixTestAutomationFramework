package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import com.api.request.model.UserCredentials;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonReaderUtil {

	public static <T> Iterator<T> loadJson(String filename, Class<T[]> clasz) {
		
		InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(filename);
	
		ObjectMapper om = new ObjectMapper();
		T[] userCredentials;
		List<T> userCredentialsList = null;
		try {
			userCredentials = om.readValue(is, clasz);
			userCredentialsList=Arrays.asList(userCredentials);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return userCredentialsList.iterator();
	
	}

}
