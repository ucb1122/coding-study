package com.main.first.level18;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_7 {

    static char [][] alphabet = {
        {'A', 'B', 'C'},
        {'A', 'G', 'H'},
        {'H', 'I', 'J'},
        {'K', 'A', 'B'},
        {'A', 'B', 'C'}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Character, Integer> map = new TreeMap<>();

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 3; j++) {
                map.put(alphabet[i][j], map.getOrDefault(alphabet[i][j],0) + 1);
            }
        }

        for(Map.Entry<Character, Integer> m : map.entrySet()){
            if(m.getValue() >= 0) {
                for (int i = 0; i < m.getValue(); i++) {
                    System.out.print(m.getKey());
                }
            }
        }
    }
}

// 1.이해 00:10
// 2.설계 00:54
// 3.구현 04:45
// 4.테스트 05:51