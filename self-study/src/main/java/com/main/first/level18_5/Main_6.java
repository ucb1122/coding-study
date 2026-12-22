package com.main.first.level18_5;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_6 {

    static int[][] win = {{3, 5, 1}, {4, 2, 6}};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < win.length; i++) {
            for (int j = 0; j < win[i].length; j++) {
                set.add(win[i][j]);
            }
        }

        int[] people = new int[4];

        for (int i = 0; i < 4; i++) {
            people[i] = sc.nextInt();
        }

        for (int i = 0; i < 4; i++) {
            if (set.contains(people[i])) {
                System.out.println(people[i] + "번 합격");
            } else {
                System.out.println(people[i] + "번 불합격");
            }
        }
    }
}

// 1.이해 00:05
// 2.설계 00:15
// 3.구현 02:42
// 4.테스트 03:00