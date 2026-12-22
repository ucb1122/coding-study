package com.main.first.level22;

import java.util.Scanner;

public class Main_7 {

    static Scanner sc = new Scanner(System.in);
    static char[] arr = {'A','B','C','D'};
    static char[] path = new char[3];
    static int count = 0;
    public static void main(String[] args) {
        String str = sc.next();

        run(0, str);
    }

    public static void run(int lev, String str) {
        if(lev == 3) {
            count++;
            String s = new String(path, 0, 3);
            if(s.equals(str)) {
                System.out.println(count + "번째");
            }
            return;
        }

        for (int i = 0; i < 4; i++) {
            path[lev] = arr[i];
            run(lev + 1, str);
            path[lev] = 0;
        }
    }
}

// 1.이해 01:16
// 2.설계 01:30
// 3.구현 14:59
// 4.테스트 15:05