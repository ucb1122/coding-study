package com.main.first.level17_5;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_2 {

    static int[] arr = {3, 7, 4, 1, 2, 6};
    static int[][] univer = new int[2][2];

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                univer[i][j] = sc.nextInt();
            }
        }

        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < 6; i++) {
            set.add(arr[i]);
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if(set.contains(univer[i][j])) {
                    System.out.print("OK");
                    System.out.print(" ");
                } else {
                    System.out.print("NO");
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00