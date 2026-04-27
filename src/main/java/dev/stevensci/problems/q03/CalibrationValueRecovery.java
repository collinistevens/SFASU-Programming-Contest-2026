package dev.stevensci.problems.q03;

import java.util.Scanner;

public class CalibrationValueRecovery {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int totalSum = 0;

        while (in.hasNextLine()) {
            String calibrationData = in.nextLine();

            int first = findFirstInt(calibrationData);
            int last = findFirstInt(reverse(calibrationData));

            totalSum += first * 10 + last;
        }

        System.out.println(totalSum);
    }

    private static String reverse(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    private static int findFirstInt(String input) {
        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) {
                return Character.getNumericValue(c);
            }
        }

        throw new IllegalStateException("Digit not found in input string: " + input);
    }

}
