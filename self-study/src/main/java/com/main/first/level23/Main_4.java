package com.main.first.level23;

import java.util.Arrays;
import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);
    static char[] arr = {'B','T','S','K','R'};
    static int count = 0;
    public static void main(String[] args) {
        int n = sc.nextInt();
        char[] path = new char[n];
        boolean[] used = new boolean[5];
        run(0,n,path, used);
        System.out.println(count);
    }

    public static void run(int lev, int n, char[] path, boolean[] used) {
        if(lev == n) {
            for (int i = 0; i < n; i++) {
                if(path[i] == 'S') {
                    count++;
                    return;
                }
            }
            return;
        }

        for (int i = 0; i < 5; i++) {
            if(used[i]) {
                continue;
            }

            used[i] = true;
            path[lev] = arr[i];
            run(lev + 1, n, path, used);
            used[i] = false;
        }
    }
}

// 1.이해 00:37
// 2.설계 00:45
// 3.구현 19:00
// 4.테스트 20:01