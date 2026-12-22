package com.main.first.level22;

import java.util.Scanner;

public class Main_4 {

    static Scanner sc = new Scanner(System.in);
    static int count = 1;

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            String str = sc.next();
            if (str.equals("up")){
                count++;
                if(count == 0) {
                    count++;
                }
            } else {
                count--;
                if(count == 0) {
                    count--;
                }
            }
        }

        if(count >= 1) {
            System.out.println(count);
        } else {
            System.out.println("B"+ Math.abs(count));
        }
    }
}

// 1.이해 00:28
// 2.설계 01:06
// 3.구현 03:20
// 4.테스트 03:35