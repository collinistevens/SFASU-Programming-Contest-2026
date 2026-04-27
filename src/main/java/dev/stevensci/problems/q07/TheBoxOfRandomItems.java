package dev.stevensci.problems.q07;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class TheBoxOfRandomItems {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int items = in.nextInt();
        in.nextLine();

        Set<String> uniqueItems = new HashSet<>();

        for (int i = 0; i < items; i++) {
            uniqueItems.add(in.nextLine());
        }

        System.out.println(uniqueItems.size() + 1);
    }

}
