package com.main.second.level24;

import java.util.*;

public class Main_3 {

    static String goal = "CHRISTMAS";
    static int n;
    static String[] arr;
    static boolean[] used;
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        arr = new String[n];
        used = new boolean[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }

        run(0, "");
        System.out.println(count);
    }

    static void run(int depth, String current) {
        // 가지치기: 목표 문자열의 접두사가 아니면 더 진행할 필요 없음
        if (!goal.startsWith(current)) {
            return;
        }

        if (depth == 4) {
            if (current.equals(goal)) {
                count++;
            }
            return;
        }

        for (int i = 0; i < n; i++) {
            if (used[i]) continue;

            used[i] = true;
            run(depth + 1, current + arr[i]);
            used[i] = false;
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00