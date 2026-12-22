package com.main.first.level23;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main_3 {

    static Scanner sc = new Scanner(System.in);
    static char[] arr = {'A','B','C'};
    static int count = 0;
    public static void main(String[] args) {
        int n = sc.nextInt();

        char[] path = new char[n];
        run(0, n, path);
        System.out.println(count);
    }

    public static void run(int lev, int n, char[] path) {
        if(lev == n) {
            count++;
            return;
        }

        for (int i = 0; i < 3; i++) {
            path[lev] = arr[i];
            if(lev > 1 && path[lev] == path[lev - 1] && lev > 1 && path[lev] == path[lev - 2]) continue;
            run(lev + 1, n, path);
        }
    }
}

// 1.이해 00:26
// 2.설계 00:43
// 3.구현 04:15
// 4.테스트 13:00
// 5.테스트2 22:00