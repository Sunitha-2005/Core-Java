package com.abstraction;

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("Welcome to animal park");
		
		Animal c = new Cat();
		Dog d = new Dog();
		c.sound();
		c.eat();
		c.walk();
		
		System.out.println("*************");
		d.eat();
		d.sound();
		d.walk();

	}

}
