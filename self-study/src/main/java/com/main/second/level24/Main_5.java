package com.main.second.level24;

import com.main.P;

import java.util.Scanner;

public class Main_5 {

    static String s = "MCD";
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = "";

        for (int i = 0; i < 5; i++) {
            str += sc.next();
        }

        int pos = 0;
        int count = 0;

        while(true) {
            pos = str.indexOf(s, pos);
            pos++;
            count++;
            if(str.indexOf(s, pos) == -1) {
                break;
            }
        }

        System.out.println(count);
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00