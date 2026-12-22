package com.main.first.level21_5;

import java.util.Scanner;

public class Main_8 {

    static char[][] arr = {
            {'_', '_', '_'},
            {'_', '_', '_'},
            {'A', 'T', 'K'},
            {'_', '_', '_'},
            {'_', '_', '_'}
    };

    static int col = arr.length;
    static int row = arr[0].length;

    static int[] fa = {2, 0};
    static int[] ft = {2, 1};
    static int[] fk = {2, 2};


    static int[] a = {2, 0};
    static int[] t = {2, 1};
    static int[] k = {2, 2};

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        for (int i = 0; i < 7; i++) {
            char ch = sc.next().charAt(0);
            String str = sc.next();

            move(ch, str);
        }

        arr[a[0]][a[1]] = 'A';
        arr[fa[0]][fa[1]] = '_';


        arr[t[0]][t[1]] = 'T';
        arr[ft[0]][ft[1]] = '_';


        arr[k[0]][k[1]] = 'K';
        arr[fk[0]][fk[1]] = '_';

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }

    public static void move(char ch, String str) {

        if(a[0] < 0 || a[0] > col || a[1] < 0 || a[1] > row) {
            return;
        } else if (t[0] < 0 || t[0] > col || t[1] < 0 || t[1] > row) {
            return;
        } else if (k[0] < 0 || k[0] > col || k[1] < 0 || k[1] > row) {
            return;
        }

        switch (str) {
            case("UP") :
                switch (ch) {
                    case('A'):
                        a[0] = a[0] - 1;
                        return;

                    case('T'):
                        t[0] = t[0] - 1;
                        return;

                    case('K'):
                        k[0] = k[0] - 1;
                        return;
                }
                return;
            case("DOWN") :
                switch (ch) {
                    case('A'):
                        a[0] = a[0] + 1;
                        return;

                    case('T'):
                        t[0] = t[0] + 1;
                        return;

                    case('K'):
                        k[0] = k[0] + 1;
                        return;
                }
                return;
            case("RIGHT") :
                switch (ch) {
                    case('A'):
                        a[1] = a[1] + 1;
                        return;

                    case('T'):
                        t[1] = t[1] + 1;
                        return;

                    case('K'):
                        k[1] = k[1] + 1;
                        return;
                }
                return;
            case("LEFT") :
                switch (ch) {
                    case('A'):
                        a[1] = a[1] - 1;
                        return;

                    case('T'):
                        t[1] = t[1] - 1;
                        return;

                    case('K'):
                        k[1] = k[1] - 1;
                        return;
                }
                return;
                default:
                    return;
        }
    }
}

// 1.이해 01:30
// 2.설계 03:06
// 3.구현 18:44
// 4.테스트 37:49