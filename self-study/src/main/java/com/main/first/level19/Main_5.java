package com.main.first.level19;

import java.util.Scanner;

public class Main_5 {

    static class MC {
        String burger1;
        String burger2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MC bob = new MC();
        bob.burger1 = sc.next();
        bob.burger2 = sc.next();

        MC tom = new MC();
        tom.burger1 = sc.next();
        tom.burger2 = sc.next();

        System.out.println("bob.burger1=" + bob.burger1.length());
        System.out.println("bob.burger2=" + bob.burger2.length());
        System.out.println("tom.burger1=" + tom.burger1.length());
        System.out.println("tom.burger2=" + tom.burger2.length());
    }
}