package com.main.first.level18;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_1 {

    static int[][] id = {{65000,35,42,70},{70,35,65000,1300},{65000,30000,38,42}};

    public static void main(String[] args) {

        //Scanner sc = new Scanner(System.in);
        Map<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < id.length; i++) {
            for (int j = 0; j < id[0].length; j++) {
                map.put(id[i][j], map.getOrDefault(id[i][j], 0) + 1);
            }
        }

        int maxKey = 0;
        int maxValue = Integer.MIN_VALUE;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxValue) {
                maxValue = entry.getValue();
                maxKey = entry.getKey();
            }
        }
        System.out.println(maxKey);

    }
}

// 1.이해 00:24
// 2.설계 01:03
// 3.구현 05:12
// 4.테스트 05:18