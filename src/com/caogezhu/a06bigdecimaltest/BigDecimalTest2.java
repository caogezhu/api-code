package com.caogezhu.a06bigdecimaltest;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalTest2 {
    public static void main(String[] args) {
        /*
            常见的成员方法：
                public BigDecimal    add(BigDecimal val)                加法
                public BigDecimal    subtract(BigDecimal val)           减法
                public BigDecimal    multiply(BigDecimal val)           乘法
                public BigDecimal    divide(BigDecimal val)             除法，获取商
                public BigDecimal[] divideAndRemainder(BigDecimal val)   除法，获取商和余数

                public boolean       equals(Object x)                   比较
                public BigDecimal    pow(int exponent)                  次方
                public BigDecimal    max/min(BigDecimal val)            最大值/最小值
        */

        // 1.获取对象
        BigDecimal b1 = new BigDecimal("100.0");
        BigDecimal b2 = new BigDecimal("3.0");

        // 2.加法
        BigDecimal b3 = b1.add(b2);
        System.out.println(b3);

        // 3.减法
        BigDecimal b4 = b1.subtract(b2);
        System.out.println(b4);

        // 4.乘法
        BigDecimal b5 = b1.multiply(b2);
        System.out.println(b5);

        // 5.除法，获取商
/*        BigDecimal b6 = b1.divide(b2);
        System.out.println(b6);*/

        BigDecimal[] arr = b1.divideAndRemainder(b2);
        System.out.println(arr.length);
        System.out.println(arr[0]);
        System.out.println(arr[1]);

        // 6.需求，如果不想看到商和余数，就想看到整个结果 33.33
        BigDecimal b7 = b1.divide(b2, RoundingMode.HALF_UP);
        System.out.println(b7);

        // 第一个参数：除数
        // 第二个参数：小数点后保留几位
        // 第三个参数：舍入模式 RoundingMode.HALF_UP 四舍五入
        BigDecimal b8 = b1.divide(b2, 2, RoundingMode.HALF_UP);
        System.out.println(b8);
    }
}
