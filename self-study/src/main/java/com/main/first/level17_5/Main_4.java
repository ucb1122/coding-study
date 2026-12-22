package com.main.first.level17_5;

import java.util.Scanner;

public class Main_4 {

    static char[][] arr = {{'G', 'K', 'T'},{'P', 'A', 'C'}};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        char first = sc.next().charAt(0);
        char second = sc.next().charAt(0);

        boolean f = false;
        boolean s = false;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                if(arr[i][j] == first) {
                    f = true;
                }

                if(arr[i][j] == second) {
                    s = true;
                }
            }
        }

        if(f && s) {
            System.out.println("대발견");
        } else if(f || s){
            System.out.println("중발견");
        } else {
            System.out.println("미발견");
        }
    }
}

// 1.이해 00:07
// 2.설계 00:30
// 3.구현 02:00
// 4.테스트 02:10