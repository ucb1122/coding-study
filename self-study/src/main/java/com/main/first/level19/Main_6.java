package com.main.first.level19;

import java.util.Scanner;

public class Main_6 {

    static class Train {

        int win;
        String name;

        Train(int win, String name) {
            this.win = win;
            this.name = name;
        }
    }

    static Train[] train = {
            new Train(15, "summer"),
            new Train(33, "cloe"),
            new Train(24, "summer"),
            new Train(28, "niki"),
            new Train(32, "jenny"),
            new Train(20, "summer"),
            new Train(40, "coco")
    };


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        int age = sc.nextInt();

        for (int i = 0; i < train.length; i++) {
            if(name.equals(train[i].name) && age == train[i].win) {
                System.out.println(i);
            }
        }
    }
}

// 1.이해 01:02
// 2.설계 03:38
// 3.구현 08:51
// 4.테스트 10:13