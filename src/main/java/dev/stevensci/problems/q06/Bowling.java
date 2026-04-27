package dev.stevensci.problems.q06;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bowling {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        List<Integer> rolls = new ArrayList<>();
        String game = in.nextLine();

        for (int i = 0; i < game.length(); i++) {
            char c = game.charAt(i);
            switch (c) {
                case 'X' -> rolls.add(10);
                case '/' -> rolls.add(10 - rolls.getLast());
                case '-' -> rolls.add(0);
                default -> rolls.add(Character.getNumericValue(c));
            }
        }

        int score = 0;
        int rollIndex = 0;

        for (int frame = 0; frame < 10; frame++) {
            int roll = rolls.get(rollIndex);

            if (frame == 9) { // 10th frame, sum all remaining rolls
                while (rollIndex < rolls.size()) {
                    score += rolls.get(rollIndex++);
                }
            } else if (roll == 10) { // Strike
                score += 10 + rolls.get(rollIndex + 1) + rolls.get(rollIndex + 2);
                rollIndex++;
            } else if (roll + rolls.get(rollIndex + 1) == 10) { // Spare
                score += 10 + rolls.get(rollIndex + 2);
                rollIndex += 2;
            } else { // Open frame
                score += roll + rolls.get(rollIndex + 1);
                rollIndex += 2;
            }
        }

        System.out.println(score);
    }

}
