package com.main.first.level23;

import java.util.Scanner;

public class Main_6 {

    static Scanner sc = new Scanner(System.in);
    static int[] arr = new int[5];
    static int[] path = new int[4];
    static int count = 0;

    public static void main(String[] args) {
        String str = sc.next();

        for (int i = 0; i < 5; i++) {
            char ch = str.charAt(i);
            arr[i] = ch - '0';
        }

        run(0);
        System.out.println(count);
    }

    public static void run(int lev) {
        if(lev == 4) {
            count++;
            return;
        }

        for (int i = 0; i < 5; i++) {
            path[lev] = arr[i];
            if(lev > 0 && Math.abs(path[lev] - path[lev-1]) > 3 ) continue;
            run(lev + 1);
        }
    }
}

// 1.이해 02:34
// 2.설계 04:26
// 3.구현 17:20
// 4.테스트 18:18