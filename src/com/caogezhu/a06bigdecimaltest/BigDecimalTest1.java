package com.caogezhu.a06bigdecimaltest;

import java.math.BigDecimal;

public class BigDecimalTest1 {
    public static void main(String[] args) {
        /*
             获取对象的两种方式：
                 构造方法
                 静态方法

              结论：
                如果当前的小数，是在double的取值范围之内的，使用静态方法来获取对象
                如果超出了double的取值范围，使用构造方法来获取对象（参数必须要以字符串的形式进行体现）
         */

        // 1. 利用构造方法来获取对象
        char[] chars = {'1','.','5'};
        BigDecimal b1 = new BigDecimal(chars);
        System.out.println(b1);

        BigDecimal b2 = new BigDecimal("1.5");
        System.out.println(b2);

        // 误区：
        //   给构造方法传递一个double类型的小数（错误）
        //   传递过来的数据就是不准确的
        BigDecimal b3 = new BigDecimal(0.226);
        System.out.println(b3); //0.2260000000000000064392935428259079344570636749267578125

        // 2. 利用静态方法来获取对象
        // 优化机制：
        //      0 - 10 提前创建好，放入到数组当中
        BigDecimal b4 = BigDecimal.valueOf(10);
        BigDecimal b5 = BigDecimal.valueOf(10);
        System.out.println(b4 == b5);
        BigDecimal b6 = BigDecimal.valueOf(0.226);
        BigDecimal b7 = BigDecimal.valueOf(0.226);
        System.out.println(b6 == b7);
    }
}
