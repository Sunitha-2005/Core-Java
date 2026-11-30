package com.oops.inheritance;

class Vehicle{
	int speed=50;
	
	void method() {
		System.out.println("The speed of a vehicle:" + speed);
		}
}
class Car extends Vehicle{
	int speed=100;
	
	 void method() {
		
		System.out.println("speed:" + speed);
		
	}
	
}
public class SingleInheritance {

	public static void main(String[] args) {
		Vehicle c = new Car();
		c.method();
		System.out.println(c.speed);
		

	}

}
