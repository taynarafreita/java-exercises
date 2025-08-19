package org.example;

import java.util.ArrayList;
import java.util.List;

public class Fibonnacci {

    public static void main(String[] args) {
        int n = 5;
        List<Long> seq = fibonnacciList(n);
        System.out.println(seq);
    }

    public static List<Long> fibonnacciList(int n) {
        List<Long> out = new ArrayList<>();

        if (n <= 0) return out;

        long a = 0, b = 1;

        out.add(a);

        if (n == 1) return out;
        out.add(b);

        for (int i = 3; i <= n; i++) {
            long c = a + b;
            out.add(c);

            a = b;
            b = c;
        }
        return out;
    }
}
