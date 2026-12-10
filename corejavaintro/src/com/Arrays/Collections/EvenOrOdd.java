package com.Arrays.Collections;

import java.util.ArrayList;
import java.util.List;

public class EvenOrOdd {

	public static void main(String[] args) {
		List<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		c1.add(30);
		c1.add(7);
		System.out.println(c1);
		int ecount = 0;
		int ocount = 0;
		for (int i = 0; i < c1.size(); i++) {
			if (c1.get(i) % 2 == 0) {
				ecount++;

			} else {
				ocount++;
			}
		}
		System.out.println(ecount);
		System.out.println(ocount);

		/*
		 * Iterator<Integer> itr=c1.iterator();
		 * 
		 * while(itr.hasNext()) {
		 * 
		 * int x=itr.next(); if(x%2==0) { ecount++; }else { ocount++; } }
		 * System.out.println(ecount); System.out.println(ocount);
		 */
	}
}