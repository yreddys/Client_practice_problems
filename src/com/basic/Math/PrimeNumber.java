package com.basic.Math;

public class PrimeNumber {

	public static void prime(int n) {

		// Numbers less than 2 are not prime
		if (n < 2) {
			System.out.println("Not a prime number");
			return;
		}

		// Check divisibility from 2 to n-1
		for (int i = 2; i < n; i++) {

			// If divisible, it is not a prime number
			if (n % i == 0) {
				System.out.println("Not a prime number");
				return;
			}
		}

		// No divisors found, so it is prime
		System.out.println("Prime number");
	}

	public static void main(String[] args) {
		int n = 3;
		prime(n);
	}
}
