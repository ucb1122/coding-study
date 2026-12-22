package com.main.first.level21_5;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_5 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Map<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < 8; i++) {
            int n = sc.nextInt();
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> m : map.entrySet()) {
            for (int i = 0; i < m.getValue(); i++) {
                System.out.print(m.getKey() + " ");
            }
        }
    }
}

// 1.이해 01:22
// 2.설계 02:28
// 3.구현 07:41
// 4.테스트 08:00