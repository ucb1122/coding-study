package com.main.first.level17;

import java.util.Scanner;

public class Main_7 {

    static int[][] first = {{0,0,1,0,0},{0,0,1,1,1}};
    static int[][] second = {{3,5,4,1,1},{3,5,2,5,6}};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int target = sc.nextInt();
        boolean answer = false;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 5; j++) {
                if(first[i][j] == 1 && second[i][j] == target) {
                    answer = true;
                }
            }
        }

        if(answer) {
            System.out.println(target + " 있음");
        } else {
            System.out.println(target + " 없음");
        }
    }
}

// 1.이해 00:37
// 2.설계 02:46
// 3.구현 06:24
// 4.테스트 10:29