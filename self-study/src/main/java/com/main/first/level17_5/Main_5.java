package com.main.first.level17_5;

import java.util.Scanner;

public class Main_5 {

    static int[] arr = {3, 5, 4, 2, 6, 6, 5};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] bit = new int[7];

        for (int i = 0; i < arr.length; i++) {
            bit[i] = sc.nextInt();
        }

        String answer = "";

        for (int i = 0; i < arr.length; i++) {
            if(bit[i] == 0) {
                answer += "0";
            } else {
                answer += "7";
            }
        }

        System.out.println(answer);
    }
}

// 1.이해 00:58
// 2.설계 01:52
// 3.구현 04:00
// 4.테스트 05:15