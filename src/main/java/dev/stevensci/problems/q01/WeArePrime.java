package dev.stevensci.problems.q01;

import java.util.Scanner;

public class WeArePrime {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int pairs = in.nextInt();
        in.nextLine();

        for (int i = 0; i < pairs; i++) {
            int a = in.nextInt();
            int b = in.nextInt();

            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }

            System.out.println((a == 1 ? "Yes" : "No") + ". GCD: " + a);
        }
    }

}
