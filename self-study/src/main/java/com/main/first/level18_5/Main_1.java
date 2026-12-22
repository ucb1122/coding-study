package com.main.first.level18_5;

import com.main.P;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char [][] arr = new char[2][3];

        arr[0][0] = 'G';
        arr[0][1] = 'K';
        arr[0][2] = 'G';

        for (int i = 0; i < 3; i++) {
            arr[1][i] = sc.next().charAt(0);
        }

        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                map.put(arr[i][j], map.getOrDefault(arr[i][j], 0) + 1);
            }
        }

        boolean answer = false;

        for(Map.Entry<Character, Integer> m : map.entrySet()) {
            if(m.getValue() >= 3) {
                answer = true;
                System.out.println("존재");
                break;
            }
        }

        if(answer == false) {
            System.out.println("없음");
        }
    }
}

// 1.이해 00:44
// 2.설계 00:47
// 3.구현 06:08
// 4.테스트 06:30