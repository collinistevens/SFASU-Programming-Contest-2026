package dev.stevensci.problems.q05;

import java.util.Scanner;

public class Busted {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int dealer = getHandValue(scanner.nextLine());

        System.out.println(dealer + " dealer");

        for (int i = 0; i < 4; i++) {
            printHandStatus(dealer, scanner.nextLine());
        }
    }

    private static void printHandStatus(int dealer, String hand) {
        int value = getHandValue(hand);
        System.out.println(value + " " + getStatus(dealer, value));
    }

    private static int getHandValue(String hand) {
        String[] cards = hand.split(" ");

        int value = 0;
        int aceCount = 0;

        for (String card : cards) {
            char c = card.charAt(0);

            if (c == 'A') aceCount++;

            int cardValue = switch (c) {
                case 'A' -> 11;
                case 'T', 'J', 'Q', 'K' -> 10;
                default -> c - '0';
            };

            value += cardValue;
        }

        while (value > 21 && aceCount > 0) {
            value -= 10;
            aceCount--;
        }

        return value;
    }

    private static String getStatus(int dealer, int hand) {
        if (hand > 21) {
            return "bust";
        } else if (hand < dealer) {
            return "lose";
        } else if (hand == dealer) {
            return "tie";
        } else {
            return "win";
        }
    }

}
