package com.main;

import java.util.Arrays;

public class P2 {

    static int[][] arr = {
            {4, 5, 1, 9},
            {9, 5, 3, 3},
            {4, 4, 5, 6}
    };

    static int[] path = new int[3];

    public static void main(String[] args) {
        run(0);
    }

    public static void run(int lev) {
        if(lev == 3) {
             sum(lev);
            return;
        }

        for (int i = 0; i < 4; i++) {
            path[lev] = arr[lev][i] ;
            run(lev + 1);
            path[lev] = 0;
        }
    }

    public static void sum(int lev) {
        int sum = 0;
        for (int i = 0; i < lev; i++) {
            sum += path[i];
            System.out.println(path[i]);
        }
        System.out.println(sum);
    }
}
