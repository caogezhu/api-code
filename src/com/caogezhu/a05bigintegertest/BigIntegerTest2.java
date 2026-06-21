package com.caogezhu.a05bigintegertest;

import java.math.BigInteger;

public class BigIntegerTest2 {
    public static void main(String[] args) {
        /*
                    常见的成员方法：
            public BigInteger   add(BigInteger val)                  加法
            public BigInteger   subtract(BigInteger val)             减法
            public BigInteger   multiply(BigInteger val)              乘法
            public BigInteger   divide(BigInteger val)               除法，获取商
            public BigInteger[] divideAndRemainder(BigInteger val)    除法，获取余数
            public boolean      equals(Object x)                     比较
            public BigInteger   pow(int exponent)                    次方
            public BigInteger   max/min(BigInteger val)              最大值/最小值
         */
        // 获取对象
        BigInteger b1 = BigInteger.valueOf(100);
        BigInteger b2 = BigInteger.valueOf(3);

        // 加法
        // 细节：在进行计算的时候，不会影响原来的值，而是产生了一个新的对象
        BigInteger b3 = b1.add(b2);
        System.out.println(b3);

        // 减法
        BigInteger b4 = b1.subtract(b2);
        System.out.println(b4);

        // 乘法
        BigInteger b5 = b1.multiply(b2);
        System.out.println(b5);

        // 除法，获取商
        BigInteger b6 = b1.divide(b2);
        System.out.println(b6);

        // 除法，获取余数
        BigInteger[] arr = b1.divideAndRemainder(b2);
        System.out.println(arr.length);
        System.out.println(arr[0]);
        System.out.println(arr[1]);

        // 比较
        boolean b = b1.equals(b2);
        System.out.println(b);

        // 次方
        BigInteger b7 = b1.pow(2);
        System.out.println(b7);

        // 最大值/最小值
        // 返回最大值的内存地址进行返回
        BigInteger max = b1.max(b2);
        System.out.println(max == b1);
        System.out.println(max);
    }
}
