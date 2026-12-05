package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

import com.api.request.model.UserCredentials;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectMapperDemo {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		// TODO Auto-generated method stub
		
		InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("testData/demo.json");
	
		ObjectMapper om = new ObjectMapper();
		UserCredentials[] userCredentials = om.readValue(is, UserCredentials[].class);
		
		for(UserCredentials u:userCredentials) {
			System.out.println(u.username());
		}
		
		List<UserCredentials> userCredentialsList=Arrays.asList(userCredentials);
		
		userCredentialsList.iterator();
	
	
	}

}
