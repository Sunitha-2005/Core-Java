package com.Arrays.Collections;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a given numbers");
		int n = sc.nextInt();
		LinkedList<Integer> list1=new LinkedList<>();
		
		while(n>0) {
			int digit=n%10;
			list1.add(digit);
			n=n/10;
			
		}
		System.out.println("before list reversed manually number is: " + list1);
		int i=0;
		int j=list1.size()-1;
		while(i<j) {
			int temp=list1.get(i);
			list1.set(i, list1.get(j));
			list1.set(j,temp);
			i++;
			j--;
		}
		System.out.println("original Reversed number is :" + list1);
		System.out.print("Reversed number is:");
		for(int i1=0;i1<list1.size();i1++) {
			System.out.print(list1.get(i1));
		}
		

	}

}
