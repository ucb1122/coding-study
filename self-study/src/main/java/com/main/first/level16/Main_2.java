package com.main.first.level16;

import java.util.HashMap;
import java.util.Scanner;

public class Main_2 {
    static char [][] str = {{'A','B','K', 'T'},{'K', 'F', 'C', 'F'},{'B','B', 'Q', 'Q'},{'T','P', 'Z', 'F'}};
    static int row = str[0].length;
    static int col = str.length;
    static int answer = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Character, Integer> map = new HashMap<>();

        // 맵에다가 넣기
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                char c = str[i][j];
                map.put(c, map.getOrDefault(c,0) + 1);
            }
        }

        // 입력 받아서 확인 후 answer 에 넣기
        for (int i = 0; i < 2; i++) {
            char ch = sc.next().charAt(0);
            answer += map.get(ch);
        }
        System.out.println(answer);
    }
}
