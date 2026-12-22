package com.main.first.level20;

import java.util.Scanner;

public class Main_7 {

    static Scanner sc = new Scanner(System.in);
    static int[] arr = {3,7,4,1,9,4,6,2};

    public static void main(String[] args) {
        int index =sc.nextInt();
        recursion(index);
    }

    public static void recursion(int x) {
        if(x == 0) {
            System.out.print(arr[x] + " ");
            return;
        }
        System.out.print(arr[x] + " ");
        recursion(x-1);
        System.out.print(arr[x] + " ");
    }
}

// 1.이해 00:28
// 2.설계 00:39
// 3.구현 04:00
// 4.테스트 04:11