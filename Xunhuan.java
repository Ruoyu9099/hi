package com.example.demo;
public class Xunhuan {
    public static void main(String[]args) {
        for (int i = 1; i < 3; i++) {
            for (int j = 1; j < 4; j++) {
                if (i ==1 && j == 2) {
                    continue;
                }
                System.out.println("i=" + i + "j=" + j);
            }
        }

    }
}
//循环语句的continue
//continue语句会跳过当前循环的剩余语句，并继续下一次循环。
//循环语句的break
//break语句会跳出当前循环，并继续执行下一条循环。
//continue和break语句的跳转条件
//continue和break语句的跳转条件是循环的结束条件。
//continue和break语句的跳转条件是循环的开始条件。
