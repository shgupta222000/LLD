package GPTPractice;
/*
Problem 1: Write a Lambda to Check if a String is a Palindrome
📘 Problem Statement:
You are given a string. Write a lambda expression that checks whether the string is a palindrome (reads the same forward and backward).
 */

import java.sql.SQLOutput;

@FunctionalInterface
interface PalindromeChecker{
    boolean isPalindrome(String str);
}
public class Q1 {
    public static void main(String[] args) {
        PalindromeChecker checker = s->{
            String reversed = new StringBuilder(s).reverse().toString();
            return s.equalsIgnoreCase(reversed);
        };

        System.out.println(checker.isPalindrome("madam"));   // true
        System.out.println(checker.isPalindrome("Shubham")); // false
        System.out.println(checker.isPalindrome("RaceCar")); // true
    }
}
