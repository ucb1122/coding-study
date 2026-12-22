package com.main.first.level16_5;

import java.util.Scanner;

public class Main_6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        char min = str.charAt(0);
        char max = str.charAt(0);

        int mini = 0;
        int maxi = 0;

        for (int i = 0; i < str.length(); i++) {
            if (min > str.charAt(i)) {
                min = str.charAt(i);
                mini = i;
            }
            if (max < str.charAt(i)) {
                max = str.charAt(i);
                maxi = i;
            }
        }
        System.out.println(maxi);
        System.out.println(mini);
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00