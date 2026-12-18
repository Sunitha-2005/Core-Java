package com.Arrays.Collections;

import java.util.Scanner;
import java.util.Stack;

public class Stack1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter brackets:");
        String str = sc.nextLine();

        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {

                s.push(ch);

            } else if (ch == ')' || ch == ']' || ch == '}') {

                if (s.isEmpty()) {
                    System.out.println(false);
                    return;
                }

                char top = s.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {

                    System.out.println(false);
                    return;
                }
            }
        }

        if (s.isEmpty()) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

       
    }
}



