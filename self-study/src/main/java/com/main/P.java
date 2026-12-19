package com.main;

import java.util.*;

public class P {
    static int[][] arr = {{4, 5, -1}, {2,-3,-4}, {0,1,2}};
    static int [] path = new int [4];
    static boolean[][] used = new boolean[3][3];
    static int count;

    public static void main(String[] args) {
        run(0, 1);
        System.out.println(count);
    }

    public static void run(int lev, int pro) {
        if (lev == 4) {
            count++;
             System.out.println(pro);
//            System.out.println(Arrays.toString(path));
            return;
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (used[i][j]) {
                    continue;
                }
                used[i][j] = true;
                path[lev] = arr[i][j];
                run(lev + 1, pro * arr[i][j]);
                used[i][j] = false;
            }
        }
    }
}


