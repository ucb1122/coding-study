package com.main.first.level17_5;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main_12 {

    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] arr = new char[5][5];
        char c = 'A';

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][j] = c;
                c++;
            }
        }

        char target = sc.next().charAt(0);

        boolean[][] visited = new boolean[5][5];
        Queue<int[]> q = new LinkedList<>();

        visited[2][2] = true;
        q.add(new int[]{2, 2});

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int y = cur[0];
            int x = cur[1];

            for (int i = 0; i < 4; i++) {
                int ny = y + dy[i];
                int nx = x + dx[i];

                if (ny < 0 || ny >= 5 || nx < 0 || nx >= 5 || visited[ny][nx]) {
                    continue;
                }

                if (arr[ny][nx] == target) {
                    int answerY = ny - 2;
                    int answerX = nx - 2;
                    System.out.println(answerY + "," + answerX);
                    return;
                }

                visited[ny][nx] = true;
                q.add(new int[]{ny, nx});
            }
        }
    }
}

// 1.이해 00:24
// 2.설계 12:08
// 3.구현 42:50
// 4.테스트 43:15