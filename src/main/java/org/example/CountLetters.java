package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CountLetters {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Type a number: ");
        String input = sc.nextLine();
        sc.close();

        List<String> result = new ArrayList<>();
        decode(input, "", result);

        System.out.println("Count: " + result.size());
        for (String code : result) {
            System.out.println(code);
        }
    }

    private static void decode(String digits, String current, List<String> result) {
        if (digits.length() == 0) {
            result.add(current);
            return;
        }

        int num1 = Integer.parseInt(digits.substring(0, 1));
        if (num1 >= 1 && num1 <= 9) {
            decode(digits.substring(1), current + (char) ('a' + num1 - 1), result);
        }

        if (digits.length() >= 2) {
            int num2 = Integer.parseInt(digits.substring(0, 2));
            if (num2 >= 10 && num2 <= 26) {
                decode(digits.substring(2), current + (char) ('a' + num2 - 1), result
                );
            }
        }
    }


}
