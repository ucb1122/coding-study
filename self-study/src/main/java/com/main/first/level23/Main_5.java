package com.main.first.level23;

import java.util.Scanner;

public class Main_5 {

    static char[] arr = {'E', 'W', 'A', 'B', 'C'};

    static Scanner sc = new Scanner(System.in);
    static char[] path = new char[4];
    static boolean[] used = new boolean[5];

    public static void main(String[] args) {
        char ch = sc.next().charAt(0);
        run(0, ch);
    }

    public static void run(int lev, char ch) {
        if(lev == 4) {
            System.out.println(new String(path, 0, lev));
            return;
        }

        for (int i = 0; i < 5; i++) {
            if(arr[i] == ch) {
                continue;
            }

            path[lev] = arr[i];

            if(used[i]) continue;
            used[i] = true;
            run(lev + 1, ch);
            used[i] = false;
        }
    }
}

// 1.이해 01:04
// 2.설계 02:00
// 3.구현 08:48
// 4.테스트 11:09