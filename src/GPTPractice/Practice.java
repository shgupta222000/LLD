package GPTPractice;
/*
 Must-Do Practice Questions
You should try:

Create a custom functional interface MathProcessor to:

Square a number

Cube a number

Convert number to binary

Use built-in Function<T,R> to:

Trim and lowercase a string

Extract substring

Append a suffix
 */

import java.util.function.Function;

@FunctionalInterface
interface MathProcessor{
    int solve(int number);
}

public class Practice {

    public static void main(String[] args) {
        //int number;
        MathProcessor square = number->{int t = number*number;
            return t;
        };
        MathProcessor cube = number -> {int t = number*number*number; return t;};

        MathProcessor binaryToInt = number -> {
            System.out.println("Binary of " + number + " is: " + Integer.toBinaryString(number));
            return 0; // Optional, just for demonstration
        };
        System.out.println("Square :"+ square.solve(4));
        System.out.println("cube :"+ cube.solve(5));
        binaryToInt.solve(10);

        // Built-in Function<T, R> examples
        Function<String, String> trimAndLower = str -> str.trim().toLowerCase();
        Function<String, String> extractSubstring = str -> str.length() > 5 ? str.substring(0, 5) : str;
        Function<String, String> appendSuffix = str -> str + "_processed";

        String input = "  HeLLoWorld  ";
        System.out.println("\nOriginal: '" + input + "'");
        System.out.println("Trim + Lowercase: '" + trimAndLower.apply(input) + "'");
        System.out.println("Substring(0,5): '" + extractSubstring.apply(input.trim()) + "'");
        System.out.println("Append suffix: '" + appendSuffix.apply(input.trim()) + "'");

    }
}
