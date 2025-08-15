package com.practise.objects;

public class Fibonacci {
	
	public static void main(String[] args) {
		int n = 10;
		fibonacci(n);
		System.out.println(factorial(n));
	}

	static void fibonacci(int n) {
		int a = 0;
		int b = 1;
		int c;
		for (int i = 2; i <= n; i++) {
			System.out.println(a);
			c = a + b;
			a = b;
			b = c;

		}
	}
	
	static int factorial(int n) {
		if(n==1) {
			return 1;
		}
		return n*factorial(n-1);
	}

}
