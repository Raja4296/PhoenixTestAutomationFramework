package com.database;

import io.github.cdimascio.dotenv.Dotenv;

public class DotenvRunner {
	public static void main(String[] args) {
		Dotenv dotEnv = Dotenv.load();
		String string = dotEnv.get("DB_URL");
		System.out.println(string);
	}
}