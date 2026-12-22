package com.main.first.level16;

import java.util.Scanner;

public class Main_1 {
    static int num = 3; //배열 수
    static int len = 10; // 배열 크기

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] arr = new char[num][len];

        // 2차원 배열 넣기
        System.out.println("각 문장을공백없이 입력해주세요.");

        for(int i = 0; i < num; i++) {
            System.out.print("입력: ");
            String s = sc.nextLine();

            if (s.length() > 10 || s.length() <= 0) {
                System.out.println("1자 이상 10자 이하로 다시 작성하시오.");
                break;
            }

            for (int j = 0; j < s.length(); j++) {
                arr[i][j] = s.charAt(j);
            }
        }

        // 2차원 배열에서 꺼내서 마지막 찾기
        String answer = "";

        for (char[] row : arr) {
            int lastIdx = -1;
            for (int i = 0; i < len; i++) {
                if (row[i] == '\0') {
                    break;
                }
                lastIdx = i;
            }
            if (lastIdx >= 0) {
                answer += row[lastIdx];
            }
        }
        System.out.println();
        System.out.println(answer);
    }
}

