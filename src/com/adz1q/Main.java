package com.adz1q;

public class Main {
    public static void main(String[] args) {
        double x = 2;
        double moe = 0.0001;

        System.out.println(squareRoot(x, moe));
    }

    private static double squareRoot(double x, double moe) {
        double a = x / 2;

        do {
            a = Math.abs((a + (x / a)) / 2);
        } while (Math.abs(a - (x / a)) >= moe);

        return a;
    }
}
