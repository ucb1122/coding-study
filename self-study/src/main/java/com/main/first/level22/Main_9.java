package com.main.first.level22;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_9 {

    static Scanner sc = new Scanner(System.in);

    static String[] arr = {
            "Jason",
            "Dr.tom",
            "EXEXI",
            "GK12P",
            "POW"
    };

    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        int len1 = set.size();

        String str = sc.next();
        set.add(str);

        int len2 = set.size();

        System.out.println((len1 == len2)? "암호해제":"암호틀림");
    }
}

// 1.이해 00:21
// 2.설계 00:50
// 3.구현 05:30
// 4.테스트 05:58