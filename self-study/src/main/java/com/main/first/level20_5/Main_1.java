package com.main.first.level20_5;

import java.util.Scanner;

public class Main_1 {

    static Scanner sc = new Scanner(System.in);

    static int count = 0;
    public static void main(String[] args) {

    }

    public static void bbq() {
        if(count == 3) {
            return;
        }
        count++;
        bbq();
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00