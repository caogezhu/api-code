package com.caogezhu.a01mathtest;

import java.util.Scanner;

public class MathTest3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数：");
        int num = sc.nextInt();
        int temp = num;
        int len = (num + "").length();
        int sum = 0;
        while (num != 0) {
            int lastnum = num % 10;
            num = num / 10;
            sum += Math.pow(lastnum, len);
        }
        if (sum == temp) {
            System.out.println(temp + "是自幂数");
        } else {
            System.out.println(temp + "不是自幂数");
        }
    }
}
