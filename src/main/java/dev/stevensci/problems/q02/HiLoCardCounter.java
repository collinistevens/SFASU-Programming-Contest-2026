package dev.stevensci.problems.q02;

import java.util.Arrays;
import java.util.Scanner;

public class HiLoCardCounter {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int hands = in.nextInt();
        in.nextLine();

        for (int i = 0; i < hands; i++) {
            String player = in.nextLine();
            String dealer = in.nextLine();

            System.out.println(getHandValue(player));
            System.out.println(getHandValue(dealer));
        }
    }

    private static int getHandValue(String hand) {
        return Arrays.stream(hand.split(" "))
                .mapToInt(HiLoCardCounter::valueOf)
                .sum();
    }

    private static int valueOf(String card) {
        return switch (card) {
            case "2", "3", "4", "5", "6" -> 1;
            case "7", "8", "9" -> 0;
            case "10", "J", "Q", "K", "A" -> -1;
            default -> throw new IllegalStateException("Unexpected value: " + card);
        };
    }

}
