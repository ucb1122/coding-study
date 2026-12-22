package com.main.first.level20;

import java.util.Scanner;

public class Main_5 {

    static Scanner sc = new Scanner(System.in);
    static int index = 0;

    public static void main(String[] args) {
        String str = sc.next();
        recursion(str);
    }
    public static void recursion(String str) {

        System.out.print(str.charAt(index));
        if(index == str.length() - 1) {
            System.out.println();
            System.out.print(str.charAt(index));
            return;
        }
        index++;
        recursion(str);
        index--;
        System.out.print(str.charAt(index));
    }
}

// 1.이해 00:10
// 2.설계 00:15
// 3.구현 07:39
// 4.테스트 13:35