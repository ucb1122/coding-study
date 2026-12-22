package com.main.first.level18_5;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < 6; i++) {
            int n = sc.nextInt();
            set.add(n);
        }
        if(set.size() != 6) {
            System.out.println("도플갱어 발견");
        } else {
            System.out.println("미발견");
        }
    }
}

// 1.이해 00:05
// 2.설계 00:14
// 3.구현 02:23
// 4.테스트 02:46