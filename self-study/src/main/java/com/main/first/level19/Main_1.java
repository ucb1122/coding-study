package com.main.first.level19;

import java.util.Scanner;

public class Main_1 {

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};


    static int[][] arr = {
        {3, 5, 4},
        {1, 1, 2},
        {1, 3, 9}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int y = sc.nextInt();
        int x = sc.nextInt();

        int col = arr.length;
        int row = arr[0].length;

        int sum = 0;

        for (int i = 0; i < 4; i++) {

            int ndx = x;
            int ndy = y;

            ndx += dx[i];
            ndy += dy[i];

            if(ndx < 0 || ndx >= row || ndy < 0 || ndy >= col) {
                continue;
            }

            sum += arr[ndy][ndx];
        }

        System.out.println(sum);
    }
}

// 1.이해 00:43
// 2.설계 01:30
// 3.구현 08:32
// 4.테스트 19:50
// 5.테스트2 24:52