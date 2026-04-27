package dev.stevensci.problems.q12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class BacterialBloom {

    private static final int DAYS = 256;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        List<Long> bacteria = new ArrayList<>(Collections.nCopies(9, 0L));

        for (String bacterium : in.nextLine().split(",")) {
            int stage = Integer.parseInt(bacterium);
            bacteria.set(stage, bacteria.get(stage) + 1);
        }

        for (int day = 0; day < DAYS; day++) {
            Collections.rotate(bacteria, -1);
            bacteria.set(6, bacteria.get(6) + bacteria.get(8));
        }

        System.out.println(bacteria.stream().mapToLong(Long::longValue).sum());
    }

}
