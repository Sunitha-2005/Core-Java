package com.oops.ExceptionHandling;

import java.util.Scanner;

class InvalidAgeForException extends Exception {
	public InvalidAgeForException() {
		super();
	}
	
}
class InvalidLicenseNumberException extends Exception {
	public InvalidLicenseNumberException () {
		super();
	}
}
class DrivingTestNotQualifiedException extends Exception{
	public DrivingTestNotQualifiedException() {
		super();
	}
}
class InsufficientAmountException extends Exception{
	public InsufficientAmountException() {
		super();
	}
}
public class VehicleRegistration {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter customer age");
			int customerage=sc.nextInt();
			if(customerage>=18) {
				System.out.println("You are eligible");
			}else {
				throw new InvalidAgeForException();
			}
			try {
				System.out.println("Enter LicenseNumber");
				String licensenumber=sc.next();
				if(licensenumber.length()>=8) {
					System.out.println("you are license number is valid");
				}else {
					throw new InvalidLicenseNumberException();
				}
				try {
					System.out.println("Enter is drivertestqualified (true/false)");
					boolean flag=sc.nextBoolean();
					if(flag) {
						System.out.println("your test is qualified");
					}else {
						throw new DrivingTestNotQualifiedException();
					}
					try {
						System.out.println("Enter Amount");
						double amount=sc.nextDouble();
						if(amount>=1500) {
							System.out.println("Minimun amount is for registration is 1500");
							System.out.println("Registration successfull");
						}else {
							throw new InsufficientAmountException();
						}
						
					}catch(InsufficientAmountException e) {
						System.out.println("insuffient amount");
						System.out.println("Registration unsuccessfull");
						
					}
					
				}catch(DrivingTestNotQualifiedException e) {
					System.out.println("not qualified test");
					System.out.println("Registration unsuccessfull");
				}
				
			}catch(InvalidLicenseNumberException e) {
				System.out.println("invalid license number");
				System.out.println("Registration unsuccessfull");
			}
		}catch(InvalidAgeForException e) {
			System.out.println("invalid age ");
			System.out.println("Registration unsuccessfull");
		}
	}
}
			
				
			
			