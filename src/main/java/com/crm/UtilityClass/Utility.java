package com.crm.UtilityClass;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Utility {
			public static String plusDate(String pattern, int dates) {
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
	            return ((LocalDateTime.now()).plusDays(dates)).format(formatter);
			}

			public static String todayDate(String pattern) {
				 DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
				 return (LocalDateTime.now()).format(formatter);
			}
			public static String dynName(int bound, String name) {
				Random r=new Random();
				long num = r.nextLong(bound);
				return name+num+"@gmail.com";
			}
			
			public static String dynDateandTime(String name) {
				String dateTime = LocalDateTime.now().toString().replace(":", "-");
				return name+dateTime;
			}
			

		
		}