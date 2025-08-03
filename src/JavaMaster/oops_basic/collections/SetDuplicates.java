package JavaMaster.oops_basic.collections;
/*
✅ Day 3: HashSet and Uniqueness
Accept a list of names

Use a HashSet to remove duplicates

Print all unique names
 */

import java.util.HashSet;
import java.util.Scanner;

public class SetDuplicates {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        HashSet<String> uniqueNames =new HashSet<>();

        System.out.println("Enter 5 names (duplicate allowed");
        for(int i=0;i<5;i++)
        {
            System.out.println("name"+ i+1+ ":");
            String name =sc.nextLine();
            uniqueNames.add(name);
        }
        System.out.println("unique names:");

        for(String name :uniqueNames)
        {
            System.out.println(name);
        }
    }
}
