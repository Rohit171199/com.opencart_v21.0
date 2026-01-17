package com.Opencart.utilites;

import org.apache.commons.lang3.RandomStringUtils;

public class RandomInputs{
	
	@SuppressWarnings("deprecation")
	public String randomString() {
		return RandomStringUtils.randomAlphabetic(5);
	}
	
	@SuppressWarnings("deprecation")
	public String randomNumber() {
		return RandomStringUtils.randomNumeric(10);
	}
	
	public String randomAlphaNumeric() {
		@SuppressWarnings("deprecation")
		String str=RandomStringUtils.randomAlphabetic(4)+"$#"+RandomStringUtils.randomNumeric(5);
		return str;
	}

}
