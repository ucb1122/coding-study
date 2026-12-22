package com.main.first.level18_5;

import java.util.Scanner;

public class Main_11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        String str2 = str.replace("GHOSTA", "");

        if (!str.equals(str2)) {
            System.out.println("존재");
        } else {
            System.out.println("존재하지 않음");
        }
    }
}

// 1.이해 00:27
// 2.설계 00:40
// 3.구현 02:20
// 4.테스트 00:00