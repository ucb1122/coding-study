package com.main.first.level23;

import java.util.Scanner;

public class Main_2 {

    static Scanner sc = new Scanner(System.in);
    static char[] arr = new char[4];
    static char[] path = new char[4];
    static int count = 0;
    public static void main(String[] args) {
        String str = sc.next();
        for (int i = 0; i < 4; i++) {
            arr[i] = str.charAt(i);
        }

        run(0);
        System.out.println(count);
    }

    public static void run(int lev) {
        if(lev == 4) {
            count++;
            return;
        }

        for (int i = 0; i < 4; i++) {
            path[lev] = arr[i];
            if((lev > 0 && path[lev-1] == 'B' && path[lev] == 'T') || (lev > 0 && path[lev-1] == 'T' && path[lev] == 'B')) {
                continue;
            }
            run(lev + 1);
        }
    }
}

// 1.이해 00:36
// 2.설계 00:50
// 3.구현 16:00
// 4.테스트 16:36