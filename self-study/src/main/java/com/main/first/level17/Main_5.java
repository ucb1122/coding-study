package com.main.first.level17;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_5 {

    static Set<Integer> set = new HashSet<>(Arrays.asList( 3, 5, 9, 4, 2, 1));

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int first = sc.nextInt();
        int second = sc.nextInt();
        int third = sc.nextInt();

        check(first);
        check(second);
        check(third);


    }
    public static void check(int x) {
        boolean f = set.contains(x);
        if (f) {
            System.out.println(x+":존재");
        } else {
            System.out.println(x+":미발견");
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00