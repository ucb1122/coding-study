package com.main.first.level21;

import java.util.Scanner;

public class Main_8 {

    static Scanner sc = new Scanner(System.in);
    static int y = 5;
    static int x = 5;

    public static void main(String[] args) {
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String str = sc.next();
            mouse(str);
        }

    }

    public static void mouse (String str) {
        switch(str) {
            case ("up"):
                y -= 1;
                return;
            case ("down"):
                y += 1;
                return;
            case("left"):
                x -= 1;
                return;
            case("right"):
                x += 1;
                return;
            case("click"):
                System.out.println(y + "," + x);
                return;
            default:
                return;
        }
    }
}

// 1.이해 01:30
// 2.설계 02:00
// 3.구현 10:57
// 4.테스트 13:40