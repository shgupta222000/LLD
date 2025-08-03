package GPTPractice.StreamsApi;

import java.util.Arrays;
import java.util.List;

//Problem 2: Count how many strings in a list start with 'S'
public class Q2 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Shubham","Sahil","Riya","Amit", "Sneha");
        long count = names.stream().filter(name->name.startsWith("S")).count();

        System.out.println(count);
    }
}
