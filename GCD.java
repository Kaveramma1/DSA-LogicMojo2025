package com.basic;

public class GCD {

	public static void main(String[] args) {

		int a = 42;
		int b = 12;
		System.out.println(findGcd(a, b));
		System.out.println(findGcdWithEucledian(a, b));

	}

	// Approach 1
	private static int findGcd(int a, int b) {
		int result = Math.min(a, b);
		while (result > 0) {
			if (a % result == 0 && b % result == 0) {
				break;
			}
			result--;
		}
		return result;

	}

	// Approach 2:Eucledian
	static int findGcdWithEucledian(int a, int b) {
		if (b == 0) {
			return a;
		}
		return findGcdWithEucledian(b, a % b);
	}

}
