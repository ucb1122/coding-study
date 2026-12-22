package com.main.first.level18_5;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_7 {

    static String str = "MINCODING";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Set<Character> set = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            set.add(str.charAt(i));
        }

        String s = "";

        for (int i = 0; i < n; i++) {
            s += sc.next().charAt(0);
        }

        for (int i = 0; i < s.length(); i++) {
            if(set.contains(s.charAt(i))) {
                System.out.print("O");
            } else {
                System.out.println("X");
            }
        }
    }
}

// 1.이해 00:10
// 2.설계 01:05
// 3.구현 05:40
// 4.테스트 08:00