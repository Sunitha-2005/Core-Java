package com.Arrays.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Demo3 {

	public static void main(String[] args) {
		Collection<String> names=new ArrayList<>();
		names.add("Suni");
		names.add("ani");
		names.add("vijju");
		names.add("Deekshitha");
		names.add("potti");
		System.out.println(names);
		Iterator<String> itr=names.iterator();
		while(itr.hasNext()) {
			String str=itr.next();
			if(str.equals("Suni")) {
				itr.remove();
			}
			
			
		}
		System.out.println(names);

	}

}
