package com.main.first.level18;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_6 {

    static char [][] arr = {
        {'C', 'D', 'A'},
        {'B', 'M', 'Z'},
        {'Q', 'P', 'O'}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Set<Character> list = new HashSet<>();
        Set<Character> blackList = new HashSet<>();

        String str = sc.nextLine();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            blackList.add(ch);
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < 3; j++) {
                char ch = arr[i][j];
                list.add(ch);
            }
        }

        int answer = 0;
        for (char ch : list) {
            if (blackList.contains(ch)) {
                answer++;
            }
        }

        System.out.println(answer + "명");
    }
}

// 1.이해 00:33
// 2.설계 00:38
// 3.구현 06:47
// 4.테스트 08:53