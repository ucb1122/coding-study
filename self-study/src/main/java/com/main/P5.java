package com.main;

public class P5 {

    static int[] arr = {1, 4, 3, 6, -3};

    static int[] path = new int[3];
    static int answer = 12;

    public static void main(String[] args) {
        run(0, 0);
    }

    public static void run(int lev, int sum) {
        if(lev == 3) {
            if(sum == answer) {
                System.out.print(path[0] + " " + path[1] + " " + path[2] + " = " + sum + " ");
                System.out.println("O");
            } else {
                System.out.print(path[0] + " " + path[1] + " " + path[2] + " = " + sum + " ");
                System.out.println("x");
            }
            return;
        }

        for (int i = 0; i < 5; i++) {
            path[lev] = arr[i];
            run(lev + 1, sum + arr[i]);
            path[lev] = 0;
        }
    }
}
