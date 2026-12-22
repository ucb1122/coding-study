package com.main.first.level17;

import java.util.Scanner;

public class Main_8 {

    static char[] arr = {'B','T','K','I','G','Z'};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int count = 0;
        for (int i = 0; i < 4; i++) {
            char target = sc.next().charAt(0);
            for (int j = 0; j < 6; j++) {
                if(target == arr[j]) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00