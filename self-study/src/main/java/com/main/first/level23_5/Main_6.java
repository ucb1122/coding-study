package com.main.first.level23_5;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);

    static char[][] arr = {
            {'A', 'B', 'C', 'D'},
            {'B', 'B', 'A', 'B'},
            {'C', 'B', 'A', 'C'},
            {'B', 'A', 'A', 'A'}
    };

    static char[][] input = new char[4][4];

    public static void main(String[] args) {
        for (int i = 0; i < 4; i++) {
            String line = sc.next();
            for (int j = 0; j < 4; j++) {
                input[i][j] = line.charAt(j);
            }
        }

        Map<Character, Integer> map = new TreeMap<>();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if(arr[i][j] == input[i][j]) {
                    map.put(arr[i][j], map.getOrDefault(arr[i][j], 0) + 1);
                }
            }
        }

        int max = 0;
        char maxCh = ' ';
        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
            if(entry.getValue() > max) {
                max = entry.getValue();
                maxCh = entry.getKey();
            }
        }

        System.out.println(maxCh);
    }
}

// 1.이해 01:00
// 2.설계 01:31
// 3.구현 08:10
// 4.테스트 09:50