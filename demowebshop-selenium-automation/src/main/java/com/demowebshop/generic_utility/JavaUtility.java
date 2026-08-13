package com.demowebshop.generic_utility;

	import java.time.LocalDateTime;
	import java.time.format.DateTimeFormatter;
	import java.util.Random;

	public class JavaUtility {
	   
		public String getTimeStamp() {
			return LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss"));
		
		}
		
		//Generate random number
		public int getRandomNumber(int boundary) {
			Random random = new Random();
			return random.nextInt(boundary);
		}
	}


