package com.main.first.level17_5;

import java.util.Scanner;

public class Main_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        String n2 = sc.nextLine();

        if(n1.equals(n2)) {
            System.out.println("동명");
        } else {
            System.out.println("남남");
        }
    }
}

// 1.이해 00:09
// 2.설계 00:15
// 3.구현 01:50
// 4.테스트 02:04