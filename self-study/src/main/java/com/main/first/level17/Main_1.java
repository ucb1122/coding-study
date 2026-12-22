package com.main.first.level17;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_1 {

    public static void main(String[] args) {
        Set<Character> set = new HashSet<>(Arrays.asList('M', 'T', 'K', 'C'));
        Scanner sc = new Scanner(System.in);

        char ch = sc.nextLine().charAt(0);
        boolean exists = set.contains(ch);

        if(exists) {
            System.out.println("발견");
        } else {
            System.out.println("미발견");
        }
    }
}

// 1.이해 00:13
// 2.설계 00:59
// 3.구현 06:58
// 4.테스트 08:40