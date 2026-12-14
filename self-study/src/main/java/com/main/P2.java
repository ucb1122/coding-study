package com.main;

import java.util.*;

public class P {

    static char[] arr= new char[2];
    public static void main(String[] args) {
        recursion(0);
    }

    public static void recursion(int level) {
        if (level == 2) {
            System.out.println(level + " " + Arrays.toString(arr) );    
            return;
        }

        for (int i = 0; i < 4; i++) {
            arr[level] = (char) ('A' + i);
            recursion(level + 1);
            arr[level] = 0;
        }
    }
}


