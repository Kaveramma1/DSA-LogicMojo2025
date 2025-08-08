package com.basic;

public class SwapNumbers {
	
	public static void main(String[] args) {

		int a = 2;
		int b = 3;
		swapNumbers(a, b);

	}

	public static void swapNumbers(int a, int b) {
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("a:" + a + ",b:" + b);

	}

}
