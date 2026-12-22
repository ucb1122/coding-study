package com.main.first.level18;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        Map<Character, Integer> map = new TreeMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        char ch = ' ';
        int n = Integer.MIN_VALUE;
        for(Map.Entry<Character, Integer> m : map.entrySet()) {
            if(m.getValue() > n) {
                ch = m.getKey();
                n = m.getValue();
            }
        }

        System.out.println(ch);
    }
}

// 1.이해 00:09
// 2.설계 00:24
// 3.구현 04:28
// 4.테스트 04:55