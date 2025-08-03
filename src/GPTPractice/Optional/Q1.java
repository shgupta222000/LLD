package GPTPractice.Optional;

import java.util.Optional;

//✅ Problem 1: Return square of a number only if it’s even
public class Q1 {
    public static Optional<Integer>getSquareIfEven(int num){
        if(num%2==0)
        {
            return Optional.of(num*num);
        }
        else {
            return Optional.empty();
        }
    }
    public static void main(String[] args) {
        System.out.println(getSquareIfEven(4).orElse(-1));
        System.out.println(getSquareIfEven(7).orElse(-1));
    }
}
