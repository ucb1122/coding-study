package com.main.first.level22;

import java.util.Scanner;

public class Main_1 {

    static Scanner sc = new Scanner(System.in);
    static char[] arr = {'A', 'B', 'C'};
    static char[] path = new char[2];
    public static void main(String[] args) {
        run(0);
    }

    public static void run(int lev) {
        if(lev == 2) {
            System.out.println(path[0] +""+path[1]);
            return;
        }

        for (int i = 0; i < 3; i++) {
            path[lev] = arr[i];
            run(lev + 1);
            path[lev] = 0;
        }
    }
}

// 1.이해 00:05
// 2.설계 00:46
// 3.구현 02:44
// 4.테스트 04:54