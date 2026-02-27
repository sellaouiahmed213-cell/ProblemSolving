package org.waq;

import java.util.Scanner;

public class BasicDataTypes {
    public static void main(String[] args) {
        int num1;
        long num2;
        char num4;
        float num5;
        double num6;

        Scanner input = new Scanner(System.in);

        num1 = input.nextInt();
        num2 = input.nextLong();
        num4 = input.next().charAt(0);
        num5 = input.nextFloat();
        num6 = input.nextDouble();

        System.out.println(num1 +"\n"+num2+"\n"+num4+"\n"+num5+"\n"+num6);

    }
}
