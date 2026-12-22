package com.main.first.level17;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main_9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = {{3,7,4},{2,2,4},{2,2,5}};

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                map.put(arr[i][j], map.getOrDefault(arr[i][j],0) + 1);
            }
        }

        int f = sc.nextInt();
        int s = sc.nextInt();
        int th = sc.nextInt();

        int cf = map.getOrDefault(f, 0);
        int cs = map.getOrDefault(s, 0);
        int cth = map.getOrDefault(th, 0);

        int max = Math.max(Math.max(cf, cs), cth);

        int answer = 0;

        if (cf == max) {
            answer = f;
        } else if (cs == max) {
            answer = s;
        } else {
            answer = th;
        }
        System.out.println(answer);
    }
}

// 1.이해 00:19
// 2.설계 00:40
// 3.구현 06:48
// 4.테스트 07:00