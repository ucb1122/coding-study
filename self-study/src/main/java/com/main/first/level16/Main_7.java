package com.main.first.level16;

import java.util.Scanner;

public class Main_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String answer = "";

        for (int i = 0; i < 3; i++) {
            answer += sc.nextLine();
        }

        if(answer.contains("M")) {
            System.out.println("M이 존재합니다");
        }else {
            System.out.println("M이 존재하지 않습니다");
        }
    }
}
