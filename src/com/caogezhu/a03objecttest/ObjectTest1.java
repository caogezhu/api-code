package com.caogezhu.a03objecttest;

public class ObjectTest1 {
    public static void main(String[] args) {
        //public String toString()             返回对象的字符串表示形式
        Student s = new Student();

        /*
           输出语句的运行过程：
                在打印的时候，println方法的内部调用了对象的toString方法
                如果Student中没有重写toString方法，则默认调用Object类中的toString方法，打印对象的内存地址
            习惯：
                一般都会重写toString方法，打印对象的时候显示对象的属性值
         */
        System.out.println(s);
    }
}
