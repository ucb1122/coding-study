package com.main.first.level22;

import java.util.Scanner;

public class Main_5 {

    static Scanner sc = new Scanner(System.in);
    static int[] path= new int[4];
    static int date = 4;
    public static void main(String[] args) {

        int n = sc.nextInt();
        int[] arr= new int[n];


        int index = 0;
        for (int i = 1; i <= n; i++) {
            arr[index] = i;
            index++;
        }
        run(0, n, arr);
    }
    public static void run(int lev, int person, int[] arr) {
        if (lev == date) {
            for (int i = 0; i < lev; i++) {
                System.out.print(path[i]);
            }
            System.out.println();
            return;
        }

        for (int i = 0; i < person; i++) {
            path[lev] = arr[i];
            run(lev + 1, person, arr);
            path[lev] = 0;
        }
    }
}

// 1.이해 00:50
// 2.설계 01:20
// 3.구현 06:30
// 4.테스트 13:00