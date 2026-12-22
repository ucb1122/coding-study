package com.main.first.level18_5;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main_9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        Set<Character> set = new TreeSet<>();
        for (int i = 0; i < str.length(); i++) {
             set.add(str.charAt(i));
        }

        for(char c : set) {
            System.out.print(c);
        }
    }
}

// 1.이해 00:25
// 2.설계 00:35
// 3.구현 02:21
// 4.테스트 02:35