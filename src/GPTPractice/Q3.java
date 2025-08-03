package GPTPractice;
/*
3. Create and Use a Custom Functional Interface
Let’s solve this real-world-style:

✨ Problem Statement
Create a functional interface StringManipulator with a method manipulate(String) and use lambdas to:

Reverse a string

Convert it to uppercase

Remove all vowels
 */

@FunctionalInterface
interface StringManipulator
{
    String manipulate(String str);
}
public class Q3 {
    public static void main(String[] args) {
        StringManipulator reverse = s->new StringBuilder(s).reverse().toString();

        StringManipulator toUppercase = s->s.toUpperCase();

        StringManipulator removeVowels = s->s.replaceAll("[aeiouAEIOU]","");

        String input ="FunctionalInterface";

        System.out.println("Original :"+ input);
        System.out.println("Reversed :"+ reverse.manipulate(input));
        System.out.println("ToUpperCase :"+toUppercase.manipulate(input));
        System.out.println("removeVowels :"+removeVowels.manipulate(input));
    }
}
