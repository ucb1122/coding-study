package com.main;

import java.util.*;

public class P {

    static int [] arr = {1, 2, 3, 4, 5, 6};
    static int [] path = new int[3];

    public static void main(String[] args) {
        run(0, 0);
    }

    public static void run(int lev, int sum) {
        //  if(lev > 0 && path[lev - 1] == 2 || lev > 0 && path[lev - 1] == 4) return;

        if (lev == 3) {
            System.out.println(path[0] + path[1] + path[2]);
            // System.out.println(Arrays.toString(path));
            return;
        }

        for (int i = 1; i <= 6; i++) {
            if (sum >= 10) {
                continue;
            }
            path[lev] = i;
            run(lev + 1, sum + i);
            path[lev] = 1;
        }
    }
}


