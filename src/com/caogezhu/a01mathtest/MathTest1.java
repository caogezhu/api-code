package com.caogezhu.a01mathtest;

public class MathTest1 {
    public static void main(String[] args) {
        /*
        	public static int 	abs(int a) 		            获取参数绝对值         -10 -> 10
        	public static double ceil(double a) 		    向上取整               10.11 -> 11.0
        	public static double floor(double a) 		    向下取整               10.11 -> 10.0
        	public static int 	round(float a) 		        四舍五入               10.11 -> 10，10.55 -> 11
        	public static int 	max(int a,int b) 	        获取两个int值中的较大值 (10,20) -> 20
        	public static int 	min(int a,int b) 	        获取两个int值中的较小值 (10,20) -> 10
        	public static double pow(double a,double b) 	返回a的b次幂的值        (2,3) -> 8.0
        	public static double sqrt(double a) 		    返回参数的平方根的值       9 -> 3.0
        	public static double cbrt(double a) 		    返回参数的立方根的值       8 -> 2.0
        	public static double random() 	 返回值为double的随机值，范围[0.0,1.0) 作用：返回一个0.0 - 1.0（不包括1.0）之间的随机数
        */

        // 1. 不能创建Math类的对象
        // Math a = new Math();
        
        // round 四舍五入
        // 细节：跟数学里的四舍五入有一点区别
        // 如果负数的小数位，刚好是.5的时候，采取舍去操作
        // round规则：返回与参数最接近的整数，如果有多个则返回正无穷大方向
        // -----------(-2)----------(-1)-------0-----1------2-------3-----> +
        //                -1.5 -> -1                 1.5 -> 2

        // pow
        // 开根号
        // 隐藏用法
        System.out.println(Math.pow(4, 0.5));// 2.0
        System.out.println(Math.pow(4, -0.5));// 0.5
    }
}
