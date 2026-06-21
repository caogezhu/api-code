package com.caogezhu.a01mathtest;

public class MathTest2 {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        isPrime(997);
        long end = System.currentTimeMillis();
        System.out.println(end - start);
    }

    //判断一个整数是不是质数
    public static void isPrime(int number){
        for(int i = 2;i <= Math.sqrt(number);i++){
            if(number % i == 0){
                System.out.println(number+ " 不是质数 ");
                return;
            }
        }
        System.out.println(number + " 是质数 ");
    }

}
