package com.caogezhu.a03objecttest;

public class ObjectTest2 {
    public static void main(String[] args) {
        //public boolean equals(Object obj)           比较两个对象是否相等

        //总结：如果我们要比较两个对象中的属性值是否相等，重写equals方法
        Student s1 = new Student("张三", 18);
        Student s2 = new Student("李四", 18);
        System.out.println(s1.equals(s2));
    }
}
