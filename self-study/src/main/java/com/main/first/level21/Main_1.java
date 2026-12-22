package com.main.first.level21;

import java.util.Scanner;

public class Main_1 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        recursion(0);

    }
    public static void recursion(int level){
        if(level == 2) {
            return;
        }

        for (int i = 0; i < 3; i++) {
            recursion(level + 1);
        }
    }
}

// 1.이해 00:05
// 2.설계 00:10
// 3.구현 01:29
// 4.테스트 01:30