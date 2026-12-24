package com.main.second.level24;

import java.util.Arrays;
import java.util.Scanner;

public class Main_6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        int pos = 0;
        int pCount = 0;

        String str2 = str.toUpperCase();

        while(true) {
            if(str2.indexOf("PASS", pos) == -1) {
                break;
            }
            pos = str2.indexOf("PASS", pos);
            pos++;
            pCount++;
        }

        int pos2 = 0;
        int fCount = 0;


        while(true) {
            if(str2.indexOf("FAIL", pos2) == -1) {
                break;
            }
            pos2 = str2.indexOf("FAIL", pos2);
            pos2++;
            fCount++;
        }

        int sumCount = pCount + fCount;
        double answer = ((double)pCount/sumCount) * 100;
        System.out.println((int)answer + "%");
    }
}

// 1.이해 00:00
// 2.설계 00:00
// 3.구현 00:00
// 4.테스트 00:00