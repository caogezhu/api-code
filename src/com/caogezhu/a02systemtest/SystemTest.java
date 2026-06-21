package com.caogezhu.a02systemtest;

public class SystemTest {
    public static void main(String[] args) {
        /*        public static void exit(int status)               终止当前的 Java 虚拟机
                public static long currentTimeMillis()              返回当前系统的时间（毫秒值形式）
                public static void arraycopy(数据源数组,起始索引,目标数组,起始索引,拷贝个数)      数组拷贝
        */

        // 1. exit 终止当前运行的 Java 虚拟机
        // 0：正常退出 非0：异常退出
        /*
            System.out.println("开始");
            System.exit(0);
            System.out.println("结束");
            只输出开始，不输出结束
        */

        // 2. currentTimeMillis 返回当前系统时间（毫秒值形式）
        // 从1970年1月1日 8:0:0 ----> 当前时间
        //long l = System.currentTimeMillis();
        //System.out.println(l);
        //看a01MathTest2

        // 3.arraycopy 拷贝数组

        // 原数组
                int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // 目标数组
                int[] arr2 = new int[10];
        // 数组的拷贝
        // 练习: arr1  4, 5, 6, 7
        //      arr2:  0 0 0 0 0 4 5 6 7 0
        // System.arraycopy(arr1,0,arr2,0,10);
        // 第一个参数: 原数组
        // 第二个参数: 从原数组的第几个索引开始拷贝
        // 第三个参数: 目的地数组
        // 第四个参数: 拷贝到目的地数组的哪个索引上
        // 第五个参数: 拷贝几个
        System.arraycopy(arr1,3, arr2,5,4);
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }

    }
}
