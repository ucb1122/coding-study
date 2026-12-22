package com.main.first.level23_5;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main_1 {

    static Scanner sc = new Scanner(System.in);

    static int[] arr = {3,5,1,9,7};
    static LinkedList<Integer> list = new LinkedList<>();

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            list.add(arr[i]);
        }

        for (int i = 0; i < 4; i++) {
            char ch = sc.next().charAt(0);
            run(ch);
        }

        for (int i = 0; i < 5; i++) {
            System.out.print(list.get(i) + " ");
        }
    }

    public static void run(char ch) {
        if(ch == 'R') {
            list.addFirst(list.getLast());
            list.removeLast();
        } else {
            list.addLast(list.getFirst());
            list.removeFirst();
        }
    }
}

// 1.이해 00:34
// 2.설계 05:06
// 3.구현 12:12
// 4.테스트 14:34