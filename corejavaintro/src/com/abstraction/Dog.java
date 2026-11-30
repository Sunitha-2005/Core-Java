package com.abstraction;

public class Dog implements Animal {

	@Override
	public void sound() {
		System.out.println("Dog can make sound like bow bow");
		
	}

	@Override
	public void eat() {
		System.out.println("Dog can eat non veg");
	}

	@Override
	public void walk() {
		System.out.println("Dog can walk and run");
		
	}

}
