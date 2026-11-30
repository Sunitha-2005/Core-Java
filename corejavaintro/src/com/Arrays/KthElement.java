package com.Arrays;

import java.util.Arrays;

public class KthElement {

	public static void main(String[] args) {
		int[] arr= {4,5,7,1,3};
		int k=3;
		int count=0;
		int result=0;
		for(int i=0;i<arr.length;i++) {
			count=0;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					count++;
					
					
				}
			}
			if(count==k-1) {
				result=arr[i];
				break;
			}
		}
		System.out.println(result);
	}
}
				
			