package com.main.first.level20_5;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class Main_8 {

    static Scanner sc = new Scanner(System.in);
    static int[] arr1 = new int[4];
    static int[] arr2 = new int[4];
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < 4; i++) {
            int n = sc.nextInt();
            arr1[i] = n;
        }

        for (int i = 0; i < 4; i++) {
            int n = sc.nextInt();
            arr2[i] = n;
        }

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        int arr1Index = 0;
        int arr2Index = 0;

        while (arr1Index < 4 && arr2Index < 4) {
            if (arr1[arr1Index] < arr2[arr2Index]) {
                dq.addFirst(arr1[arr1Index]);
                arr1Index++;
            } else {
                dq.addFirst(arr2[arr2Index]);
                arr2Index++;
            }
        }

        while (arr1Index < 4) {
            dq.addFirst(arr1[arr1Index]);
            arr1Index++;
        }

        while (arr2Index < 4) {
            dq.addFirst(arr2[arr2Index]);
            arr2Index++;
        }

        while(!dq.isEmpty()) {
            System.out.print(dq.pollLast() + " ");
        }
    }
}

// 1.이해 00:54
// 2.설계 04:58
// 3.구현 11:10
// 4.테스트 16:38
// 5.테스트2 31:10