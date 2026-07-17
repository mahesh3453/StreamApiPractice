package com.nit.StreamAPI;

public class Task66 {
	public static void main(String[] args) {
		/*
		 * Count vowels in a String
		 * Input: String = "Stream API in Java is powerful"
		 * Task: Count vowels using chars() stream
		 * */
		
		String str = "Stream API in Java is powerful";
		
		Long count = str.chars().filter(ch -> "aeiouAEIOU".indexOf(ch) != -1).
				count();
		
		System.out.println(count);
	}
}
