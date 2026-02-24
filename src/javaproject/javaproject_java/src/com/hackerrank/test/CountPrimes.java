package com.hackerrank.test;

import java.util.HashSet;
import java.util.Set;

public class CountPrimes {

    public static void main(String[] args) {
        String s = "11375"; // Hardcoded input for testing
        int result = countPrimes(s);
        System.out.println("Output: " + result);
        System.out.println("Explanation: [11,37,5], [11,3,7,5], [113,7,5]");
    }

    public static int countPrimes(String s) {
        Set<Integer> primes = new HashSet<>();
        generatePrimes(s, 0, "", primes);
        return primes.size();
    }

    private static void generatePrimes(String s, int index, String current, Set<Integer> primes) {
        if (index == s.length()) {
            if (!current.isEmpty()) {
                int num = Integer.parseInt(current);
                if (isPrime(num)) {
                    primes.add(num);
                }
            }
            return;
        }

        // Continue the current number
        generatePrimes(s, index + 1, current + s.charAt(index), primes);

        // Start a new number
        generatePrimes(s, index + 1, "" + s.charAt(index), primes);
    }

    private static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}