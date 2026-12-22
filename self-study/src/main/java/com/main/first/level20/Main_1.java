package com.main.first.level20;

import java.util.Scanner;

public class Main_1 {

    static Scanner sc = new Scanner(System.in);

    static int n = 0;
    public static void main(String[] args) {
    bbq();
    }

    public static void bbq() {
        if(n==4) {
            return;
        }
        n++;
        bbq();
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00