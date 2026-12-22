package com.main.first.level16;

import java.util.Scanner;

public class Main_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        int n = sc.nextInt();
        int len = str.length();

        char[] arr = str.toCharArray();

        String answer = "";
        int index = 0;

        for (char c : arr) {
            if(index == n) {
                answer += 'A';
            }
            answer += arr[index];
            index++;
        }
        System.out.println(answer);
    }
}
