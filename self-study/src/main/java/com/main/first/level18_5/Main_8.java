package com.main.first.level18_5;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = "";
        for (int i = 0; i < 3; i++) {
            str += sc.nextLine();
        }

        Set<Character> set = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            set.add(str.charAt(i));
        }

        if(str.length() != set.size()) {
            System.out.print("No");
        } else {
            System.out.println("Perfect");
        }
    }
}

// 1.이해 00:22
// 2.설계 00:23
// 3.구현 03:00
// 4.테스트 03:09