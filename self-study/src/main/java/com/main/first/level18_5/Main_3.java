package com.main.first.level18_5;

import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Character, Integer> map = new TreeMap<>();

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        char maxChar = ' ';
        int maxCount = 0;

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }
        System.out.println(maxChar);
    }
}

// 1.이해 00:04
// 2.설계 00:14
// 3.구현 06:48
// 4.테스트 07:10