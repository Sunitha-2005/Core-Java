package com.oops.ExceptionHandling;

import java.util.Scanner;

public class HospitalPortal {

	public static void main(String[] args) throws Exception{
		try(Scanner sc = new Scanner(System.in)) {	
			System.out.println("Enter patient id");
			int id=sc.nextInt();
			if(id>0) {
				System.out.println("whats your reason");
				String reason=sc.next();
				if(reason!=null && !reason.matches(".*[0-9].*")) {
					System.out.println("Doctor will available");
					System.out.println("Enter your amount");
					double amount=sc.nextInt();
					if(amount>0) {
						System.out.println("Thank you");
					}else {
						throw new Exception("InvalidAmount Exception");
					}
				}else {
					throw new Exception("Invalid Reason Exception");
				}
				
			}else {
				throw new Exception("sorry!! your id is invalid");
			}
			
		}
	}
}
		
		

