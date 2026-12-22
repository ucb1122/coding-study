package com.main.first.level23;

import java.util.Scanner;

public class Main_1 {

    static Scanner sc = new Scanner(System.in);
    static char[] chArr = new char[4];
    static char[] path = new char[3];
    static boolean[] used = new boolean[4];

    public static void main(String[] args) {

        String str = sc.next();

        for (int i = 0; i < 4; i++) {
            chArr[i] = str.charAt(i);
        }
        run(0);
        }

    public static void run(int lev) {
        if(lev == 3) {
            //System.out.println(path[0] + "" + path[1] + "" + path[2] + "");
            System.out.println(path);
            return;
        }

        for (int i = 0; i < 4; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;
            path[lev] = chArr[i];
            run(lev + 1);
            used[i] = false;
        }
    }
}

// 1.이해 00:25
// 2.설계 00:28
// 3.구현 15:30
// 4.테스트 16:16