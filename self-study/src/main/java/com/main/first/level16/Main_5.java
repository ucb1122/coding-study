package com.main.first.level16;

import java.util.Scanner;

public class Main_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        int n = sc.nextInt();

        String answer = "";

        for (int i = 0; i < str.length(); i++) {
            if(i == n) {
                continue;
            }
            answer += str.charAt(i);
        }

        System.out.println(answer);
    }
}
