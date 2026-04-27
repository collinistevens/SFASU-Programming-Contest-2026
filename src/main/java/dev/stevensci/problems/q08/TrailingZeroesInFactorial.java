package dev.stevensci.problems.q08;

import java.util.Scanner;

public class TrailingZeroesInFactorial {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int iterations = input.nextInt();
        input.nextLine();

        for (int i = 0; i < iterations; i++) {
            int num = input.nextInt();
            System.out.println(calculateLeadingZeroes(num));
        }
    }

    private static int calculateLeadingZeroes(int num) {
        int total = 0;

        while (num > 0) {
            num /= 5;
            total += num;
        }

        return total;
    }

}
