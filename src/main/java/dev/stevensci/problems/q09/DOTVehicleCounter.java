package dev.stevensci.problems.q09;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DOTVehicleCounter {

    private static final Pattern PATTERN = Pattern.compile("xoxox");

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int vehicles = 0;

        for (int i = 0; i < 10; i++) {
            String road = in.nextLine();
            Matcher matcher = PATTERN.matcher(road);

            while (matcher.find()) {
                vehicles++;
            }
        }

        System.out.println("Latest 10-minute data for vehicles traversing this road:\n");
        System.out.println(vehicles + " vehicles");
    }

}
