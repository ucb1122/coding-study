package com.main.first.level17;

import java.util.Scanner;

public class Main_4 {

    static char [][] arr = {{'A', 'T', 'K', 'B' },
                    {'C','Z','F','D'},
                    {'H','G','E','I'}};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char target = sc.next().charAt(0);
        int yi = sc.nextInt();
        int xi = sc.nextInt();

        int tx = 0;
        int ty = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                if(arr[i][j] == target) {
                    tx = j;
                    ty = i;
                    break;
                }
            }
        }
        int ny = ty + yi;
        int nx = tx + xi;

        if(ny < 0 || ny < arr.length || nx < 0 || nx < arr[0].length) {
            System.out.println("에러");
        }
        System.out.println(arr[ny][nx]);
    }
}

// 1.이해 00:53
// 2.설계 02:25
// 3.구현 10:55
// 4.테스트 13:10