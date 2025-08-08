package com.basic;

public class PrimeNum {

	public static void main(String[] args) {

		int n = 32;
		System.out.println(isPrime(n));

	}

//TC O(sqrt(n))
	public static boolean isPrime(int n) {
		for (int i = 2; i < Math.sqrt(n); i++) {
			if (n % i == 0) {
				System.out.println("Number is not prime");
				return false;
			}
		}
		return true;
	}

}
