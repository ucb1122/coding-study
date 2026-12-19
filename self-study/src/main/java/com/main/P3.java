package com.main;

public class P3 {

    static int[][] arr = {
            {4, 5, 1, 9},
            {9, 5, 3, 3},
            {4, 4, 5, 6}
    };

    static int[] path = new int[3];

    public static void main(String[] args) {
        run(0, 0);
    }

    public static void run(int lev, int sum) {
        if(lev == 3) {
             sum(lev, sum);
            return;
        }

        for (int i = 0; i < 4; i++) {
            path[lev] = arr[lev][i] ;
            run(lev + 1, sum + arr[lev][i]);
            path[lev] = 0;
        }
    }

    public static void sum(int lev, int sum) {
        for (int i = 0; i < lev; i++) {
            System.out.print(path[i] + " ");
        }
        System.out.println( " = " + sum);
    }
}
