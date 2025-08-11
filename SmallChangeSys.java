package com.logic.smallchange;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SmallChangeSys {
    //化繁为简
    //1.先完成显示菜单 并可以选择菜单 给出对应提示
    //2.完成零钱通明细
    //3.完成收益入账
    //4.消费
    //5.退出
    //6.输入4时，给出退出提示
    //7.在收益入账和消费时，判断金额是否合理，并给出相应的提示

    public static void main(String[] args) {
        //定义相关变量
        boolean loop = true;
        Scanner scanner = new Scanner(System.in);
        String key = "";

        //2.完成零钱通明细思路
        //(1)可以把收益入账和消费保存到数组(2)可以使用对象(3)使用String拼接

        //3.完成收益入账 完成功能驱动增加新的变化和代码
        //定义新的变量
        double money = 0;
        double balance = 0;
        Date date = null;//date 是java.util.Date类型 表示日期


        String details = "=============零钱通明细=============";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");//可以用于日期格式化

        //4.消费
        //定义新变量，保存消费的原因
        String note = "";
        do {
            System.out.println("\n=============零钱通菜单=============");
            System.out.println("\t\t\t1 零钱通明细");
            System.out.println("\t\t\t2 收益入账");
            System.out.println("\t\t\t3 消费");
            System.out.println("\t\t\t4 退     出");
            System.out.print("请选择(1-4): ");
            key = scanner.next();

            //使用switch分支控制
            switch (key) {
                case "1":
                    System.out.println(details);
                    break;
                case "2":
                    System.out.print("收益入账金额：");
                    money = scanner.nextDouble();
                    //money的值的范围应该校验一下
                    //找不正确的金额大小，然后给出提示后break
                    if (money <= 0) {
                        System.out.println("收益入账金额需要>0");
                        break;
                    }
                    balance += money;
                    //拼接入账信息到details
                    date = new Date();//获取当前日期
                    details += "\n收益入账\t+" + money + "\t" + sdf.format(date) + "\t" + balance;
                    break;
                case "3":
                    System.out.print("消费金额：");
                    money = scanner.nextDouble();
                    //money的值的范围应该校验一下
                    //找出金额不正确的情况
                    if (money <= 0 || money > balance) {
                        System.out.println("消费金额应在0-" + balance);
                        break;
                    }
                    System.out.print("消费说明：");
                    note = scanner.next();
                    balance -= money;
                    //拼接消费信息到details
                    date = new Date();//获取当前日期
                    details += "\n" + note + "\t-" + money + "\t" + sdf.format(date) + "\t" + balance;
                    break;
                case "4":
                    //用户输入4退出时，给出提示：你要退出吗？
                    //必须正确输入y/n，否则循环询问，知道输入y/n
                    //思路
                    //1.定义一个变量choice，接受用户输入
                    //2.使用while+break，来处理接收到的输入时的y或n
                    //3.退出while后，再判断输入的是y或n，就可以决定是否退出
                    //4.建议一段代码完成一个小功能，尽量不要混在一起
                    String choice = "";
                    while (true) {//要求用户必须输入y/n，否则就一直循环
                        System.out.println("你确定要退出吗？y/n");
                        choice = scanner.next();
                        if ("y".equals(choice) || "n".equals(choice)) {
                            break;
                        }
                    }
                    //当用户退出while,进行判断
                    if (choice.equals("y")) {
                        loop = false;
                    }
                    break;
                default:
                    System.out.println("选择有误，请重新选择");
            }
        } while (loop);
        System.out.println("退出了零钱通...");
    }
}
