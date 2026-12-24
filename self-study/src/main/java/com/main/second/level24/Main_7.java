package com.main.second.level24;

import java.util.Scanner;

public class Main_7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[][] arr = {
                {"BHC", "BBQ", "KFC"},
                {"MC", "7AVE", "PAPA"},
                {"DHC", "OBS", "MOMS"}
        };

        int col = arr.length;
        int row = arr[0].length;


        int y = sc.nextInt();
        int x = sc.nextInt();

        int[] dy = {-1,0,1,0};
        int[] dx = {0,-1,0,1};

        String str = "";
        for (int i = 0; i < 4; i++) {
            int ny = y + dy[i];
            int nx = x + dx[i];

            if(ny < 0 || ny >= col || nx < 0 || nx >= row) {
                continue;
            }
            str += arr[ny][nx];
        }
        System.out.println(str);
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00