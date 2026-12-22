package com.main.first.level19;

import java.util.Scanner;

public class Main_4 {

    static class Data {
        int x;
        int y;
        int z;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Data a = new Data();
        a.x = sc.nextInt();
        a.y = sc.nextInt();
        a.z = sc.nextInt();

        Data b = new Data();
        b.x = sc.nextInt();
        b.y = sc.nextInt();
        b.z = sc.nextInt();

        System.out.println(a.x + b.x);
        System.out.println(a.y + b.y);
        System.out.println(a.z + b.z);
    }
}

// 1.이해 00:47
// 2.설계 01:44
// 3.구현 04:20
// 4.테스트 04:47