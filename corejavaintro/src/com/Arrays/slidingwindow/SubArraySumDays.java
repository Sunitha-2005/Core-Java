package com.Arrays.slidingwindow;

import java.util.Scanner;

public class SubArraySumDays {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int[] arr= {10,20,30,40,50,60};
		System.out.println("Enter sliding window size");
		int days=sc.nextInt();
		int windowsize=0;
		int avg=0;
		for(int i=0;i<days;i++) {
			windowsize+=arr[i];	
			
		}
		avg=windowsize/days;
		System.out.println("windowsize is:" + windowsize);
		System.out.println("avg is:" + avg);
	
	    for(int i=1;i<arr.length-days;i++) {
	    	windowsize=windowsize-arr[i-1];
	    	windowsize=windowsize+arr[i+days-1];
	    	System.out.println("windowsize is:" + windowsize);
	    	avg=windowsize/days;
	    	System.out.println("avg is:" + avg);
	    }
		
	}

}
