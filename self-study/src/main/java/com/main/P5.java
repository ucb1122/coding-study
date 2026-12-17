package com.main;

public class P4 {

    static int[][] arr = {
            {1, 3, -5},
            {-7, 3, 4},
            {-2, -5, -9},
            {5, 5, 4}
    };

    static int[] path = new int[4];
    static int maxNum = Integer.MIN_VALUE;

    public static void main(String[] args) {
        run(0, 1);
        System.out.println(maxNum);
    }

    public static void run(int lev, int pro) {
        if(lev == 4) {
            pro(lev, pro);
            return;
        }

        for (int i = 0; i < 3; i++) {
            path[lev] = arr[lev][i];
            run(lev + 1, pro * arr[lev][i]);
            path[lev] = 0;
        }
    }

    public static void pro(int lev, int pro) {
        for (int i = 0; i < lev ; i++) {
            System.out.print(path[i] + " ");
        }

        if(pro > maxNum) {
            maxNum  = pro;
        }
        System.out.println( " = " + pro);
    }
}
