package com.main.first.level23_5;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);

    static int[][] arr = {
            {3, 5, 4, 1},
            {1, 1, 2, 3},
            {6, 7, 1, 2}
    };

    static int[] path = new int[4];
    //static String str = "";
    static int[][] answer = new int[3][4];
    public static void main(String[] args) {
        for (int i = 0; i < 4; i++) {
            path[i] = sc.nextInt();
        }

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < 4; i++) {
            map.put(path[i], path[(i + 1) % 4]);
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                answer[i][j] = map.getOrDefault(arr[i][j], arr[i][j]);
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(answer[i][j] + " ");
            }
            System.out.println();
        }
    }
}

// 1.이해 00:36
// 2.설계 01:20
// 3.구현 12:30
// 4.테스트 14:00