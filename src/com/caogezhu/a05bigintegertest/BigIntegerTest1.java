package com.caogezhu.a05bigintegertest;

import java.math.BigInteger;

public class BigIntegerTest1 {
    public static void main(String[] args) {
        /*
            获取对象的两种方式：
                构造方法
                静态方法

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

        // 1. 利用构造方法获取对象
        // 每一次都是创建了一个新的BigInteger对象
        BigInteger b1 = new BigInteger("100");
        BigInteger b2 = new BigInteger("100");
        System.out.println(b1 == b2);
        System.out.println("-----------------------------------------");

        // 2. 利用静态方法获取对象
        // 当BigInteger类被加载到内存中的时候，会提前创建-16 ~ 16之间每一个数据都创建了对象，共计33个，放入数组当中
        // 目的：跟Integer是一样的，当使用频率高的时候，节约内存
        // 细节：如果要回去的数字比较大，超出了long的取值范围(19位,包括L)，此时只能使用构造方法的方式
        BigInteger b3 = BigInteger.valueOf(16);
        BigInteger b4 = BigInteger.valueOf(16);
        System.out.println(b3 == b4);

        BigInteger b5 = BigInteger.valueOf(17);
        BigInteger b6 = BigInteger.valueOf(17);
        System.out.println(b5 == b6);

        BigInteger b7 = BigInteger.valueOf(999999999999999999L);
        System.out.println(b7);

        // 3.直接赋值,没有这种方式的
        // 包装类 String 才行
        // BigInteger b8 = 200;
    }
}
