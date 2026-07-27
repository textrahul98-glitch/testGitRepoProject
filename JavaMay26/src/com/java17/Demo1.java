package com.java17;

public class Demo1 {
	
	public static void main(String[] args) {
		
		/*
		 * String name ="Amit";
		 * 
		 * switch(name) { case "": break; case "": break;
		 * 
		 * default:
		 * 
		 * }
		 */
		
		String status ="T";
		
		 String message= switch(status) {
		case "S" -> "Sucess";
		case "F" -> "Fail";
		case "D" -> "Default";
		default -> "pending";
		
		};
		
		System.out.println(message);
	}

}
