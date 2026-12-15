package com.Arrays.Collections;

import java.util.Scanner;

public class Range {

	public static void main(String[] args) {

	

		int arr[][] = { { 1, 5 }, { 2, 5 }, { 2, 1 }, { 5, 9 }, { 3, 14 } };

		for (int i = 0; i < arr.length; i++) {

			int check = 0;

			int start = arr[i][0];
			int end = arr[i][1];

			for (int j = 0; j < arr.length; j++) {

				int startpre = arr[j][0];
				int endpre = arr[j][1];

				if (i != j && start <= startpre && end >= endpre) {

					check = 1;
					break;
				}
			}

			System.out.println(check);
		}
	}
}