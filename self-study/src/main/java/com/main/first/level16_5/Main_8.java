package com.main.first.level16_5;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] chars = {'A', '7', '9', 'T', 'K', 'Q', 'M', 'I', 'N', 'C', 'O', 'D'};

        Set<Character> set = new HashSet<>();

        for (int i = 0; i < chars.length; i++) {
            set.add(chars[i]);
        }

        char first  = sc.next().charAt(0);
        char second  = sc.next().charAt(0);

        boolean isExist = set.contains(first);

        isExist(isExist, first);

        isExist = set.contains(second);

        isExist(isExist, second);
    }

    public static void isExist(boolean isExist, char ch) {
        if(isExist == true ) {
            System.out.println(ch + ": 존재");
        } else {
            System.out.println(ch + ": 없음");
        }
    }
}

// 1.이해 00:13
// 2.설계 02:00
// 3.구현 11:15
// 4.테스트 12:14