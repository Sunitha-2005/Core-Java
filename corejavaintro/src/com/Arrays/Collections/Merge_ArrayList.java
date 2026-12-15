package com.Arrays.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Merge_ArrayList {

	public static void main(String[] args) {
		List<Integer> list1=new ArrayList<>();
		list1.add(10);
		list1.add(50);
		list1.add(20);
		list1.add(90);
		List<Integer> list2=new ArrayList<>();
		list2.add(70);
		list2.add(40);
		list2.add(35);
		list2.add(55);	
		List<Integer> merge=new ArrayList<>();
		for(int i=0;i<list1.size();i++) {
			merge.add(list1.get(i));
		}
		for(int i=0;i<list2.size();i++) {
			merge.add(list2.get(i));
		}
		Collections.sort(merge);
		for(int i=0;i<merge.size();i++) {
			System.out.print(merge.get(i)+ " ");
		}
	}

}
