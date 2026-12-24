package com.main.second.level24;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        TreeMap<Character, Integer> map = new TreeMap<>();

        for (char i = 'A'; i <= 'K'; i++) {
            map.put(i, map.getOrDefault(i, 0));
        }

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int max = Integer.MIN_VALUE;
        char maxKey = 'A';
        for(Map.Entry<Character, Integer> entry: map.entrySet()) {
            if(entry.getValue() > max) {
                max = entry.getValue();
                maxKey = entry.getKey();
            }
        }

        System.out.println(maxKey);

        for(Map.Entry<Character, Integer> entry: map.entrySet()) {
            if(entry.getValue() == 0) {
                char c = entry.getKey();
                System.out.println(c);
                break;
            }
        }
    }
}