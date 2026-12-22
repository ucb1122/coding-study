package com.main.first.level19_5;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main_5 {

    static class Sketchbook {
        char[][] ch = new char[3][3];
    }

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        Sketchbook sb = new Sketchbook();
        Set<Character> set = new TreeSet<>();
        for (int i = 0; i < 3; i++) {
            String str = sc.next();
            for (int j = 0; j < 3; j++) {
                char ch = str.charAt(j);
                sb.ch[i][j] = ch;
                set.add(ch);
            }
        }
        for(char c : set) {
            System.out.print(c);
        }
    }
}

// 1.이해 00:56
// 2.설계 02:00
// 3.구현 09:33
// 4.테스트 13:15