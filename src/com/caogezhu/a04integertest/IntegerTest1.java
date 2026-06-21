package com.caogezhu.a04integertest;

public class IntegerTest1 {
    public static void main(String[] args) {
        /*
        获取Integer对象的方式：
            1. 构造方法
            2. 静态方法
            3. 直接赋值
        */

            // 1. 构造方法
            // 每一次都会在内存中创建一个新的Integer的对象
            Integer i1 = new Integer(100);
            Integer i2 = new Integer("100");
            System.out.println(i1 == i2);


            // 2. 静态方法
            // 当Integer类被加载到内存中的时候，会提前创建-128 ~ 127之间所有数据的对象，共计256个，放入到一个数组（Integer常量池）当中
            // 当我们利用valueOf方法获取对象的时候，判断是否在这个范围当中
            // 如果在，就不会创建新的对象，而是从数组当中获取
            // 如果不在，此时就会利用构造方法的方式去创建对象
            Integer i3 = Integer.valueOf(128);
            Integer i4 = Integer.valueOf(128);
            System.out.println(i3 == i4);


            // 3. 直接赋值
            // 就是第二种方式的简化写法
            Integer i5 = 128;
            Integer i6 = 128;
            System.out.println(i5 == i6);
    }
}
