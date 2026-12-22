package com.main.first.level20;

import java.util.Scanner;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);
    static int[] arr = new int[6];
    static int x = 0;
    public static void main(String[] args) {
        for (int i = 0; i < 6; i++) {
            arr[i]= sc.nextInt();
        }
        recursion();
    }
    public static void recursion() {
        System.out.println(arr[x]);

        if(x == 5) {
            return;
        }
        x++;
        recursion();
        x--;
        System.out.println(arr[x]);
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00