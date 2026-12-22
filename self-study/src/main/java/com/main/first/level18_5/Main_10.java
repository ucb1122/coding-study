package com.main.first.level18_5;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Character, Integer> map = new TreeMap<>();

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {
            map.put(str.charAt(i), map.getOrDefault(str.charAt(i), 0) + 1);
        }

        for(Map.Entry<Character, Integer> m : map.entrySet()) {
            System.out.println(m.getKey() + ":" + m.getValue());
        }
    }
}

// 1.이해 00:10
// 2.설계 00:20
// 3.구현 03:05
// 4.테스트 03:15