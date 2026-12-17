package com.basic.Math;

public class FactorsOfNumber {

	public static void factors(int n) {

		// Check for invalid input
		if (n <= 0) {
			System.out.println("Enter a positive number");
			return;
		}

		// Iterate from 1 to n
		for (int i = 1; i <= n; i++) {

			// Check whether i divides n completely
			if (n % i == 0) {

				// Print the factor
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {

		int n = 12;

		factors(n);
	}
}
