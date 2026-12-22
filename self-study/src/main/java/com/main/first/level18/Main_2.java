package com.main.first.level18;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_2 {

//    static int[][] arr = {{3,5,5},{1,4,9},{2,2,1}};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int n = sc.nextInt();
                map.put(n, map.getOrDefault(n, 0) + 1);
            }
        }

        for (int i = 1; i <= 9; i++) {
            map.put(i, map.getOrDefault(i, 0));
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if(entry.getValue() == 0) {
                System.out.print(entry.getKey());
                System.out.print(" ");
            }
        }
    }
}

// 1.이해 00:40
// 2.설계 01:25
// 3.구현 05:18
// 4.테스트 07:47