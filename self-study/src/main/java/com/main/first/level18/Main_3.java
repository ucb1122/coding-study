package com.main.first.level18;

import java.util.*;

public class Main_3 {

    static int[][] arr = {{1,3,3,5,1},{3,6,2,4,2}, {1,9,2,6,5}};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                map.put(arr[i][j], map.getOrDefault(arr[i][j], 0) + 1);
            }
        }

        Set<Integer> set = new HashSet<>();

        int n = sc.nextInt();

        for(Map.Entry<Integer, Integer> m : map.entrySet()) {
            if(m.getValue() == n) {
                set.add(m.getKey());
            }
        }

        for(int answer : set) {
            System.out.print(answer + " ");
        }
    }
}

// 1.이해 00:33
// 2.설계 00:55
// 3.구현 07:59
// 4.테스트 09:30