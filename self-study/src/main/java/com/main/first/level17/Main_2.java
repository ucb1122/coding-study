package com.main.first.level17;

import java.util.Scanner;

public class Main_2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {5, 9, 4,6, 1,5,8,9};

        int start = sc.nextInt();
        int target = sc.nextInt();

        int count = 0;

        for (int i = start; i < arr.length; i++) {
            if(arr[i] == target) {
                System.out.println(count);
                break;
            }
            count++;
        }
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00