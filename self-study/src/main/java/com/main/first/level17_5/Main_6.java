package com.main.first.level17_5;

import java.util.Scanner;

public class Main_6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str = "";

        for (int i = 0; i < 4; i++) {
            char ch = sc.next().charAt(0);
            str += ch;
        }

        if(str.equals("3748")) {
            System.out.println("pass");
        } else {
            System.out.println("fail");
        }
    }
}

// 1.이해 00:10
// 2.설계 00:15
// 3.구현 01:34
// 4.테스트 01:50