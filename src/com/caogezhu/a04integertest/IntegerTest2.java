package com.caogezhu.a04integertest;

public class IntegerTest2 {
    public static void main(String[] args) {
         /*
        Integer里面的常见方法:
            public static Integer valueOf(int i)               把基本数据类型变成包装类
            public int intValue()                              把包装类变回基本数据类型int

            public static int parseInt(String s)               把字符串形式的整数变成int类型

            public static String toBinaryString(int i)         获取二进制
            public static String toOctalString(int i)          获取八进制
            public static String toHexString(int i)            获取十六进制
        */

        // 1. 把基本数据类型变成包装类
        Integer i = Integer.valueOf("200");
        System.out.println(i);

        // 2.把包装类变回基本数据类型int
        // 把对象里面的属性值给获取出来
        int num = i.intValue();
        System.out.println(num);

        // 3.把字符串形式的整数变成int类型
        // 细节：
        //   如果字符串里面有非数字的内容，程序会报错
        int num2 = Integer.parseInt("123");
        System.out.println(num2 + 111);

        // 4. 进制转换方法
        int n = 10;
        System.out.println("二进制：" + Integer.toBinaryString(n));
        System.out.println("八进制：" + Integer.toOctalString(n));
        System.out.println("十六进制：" + Integer.toHexString(n));
    }
}
