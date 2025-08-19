package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {

        String name = "Taynara";
        String reversed = new StringBuilder(name).reverse().toString();

        String ovo = "race-car";
        String norm = ovo.toLowerCase().replaceAll("\\s+", "");
        boolean isPalindrome = norm.equals(new StringBuilder(norm).reverse().toString());

        System.out.println("Name: " + name + " Name Reversed: " + reversed);
        System.out.println("Ovo: " + ovo + " Is Palindrome: "+ isPalindrome);
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String normalize = input.toLowerCase().replaceAll("\\s+", "");
        String reverse = new StringBuilder(normalize).reverse().toString();
        boolean isPalindromee = normalize.equals(reverse);

        System.out.println(normalize + " - " + reverse + " - " + isPalindromee);
    }


}
