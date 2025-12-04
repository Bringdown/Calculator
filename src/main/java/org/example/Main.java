package org.example;

import org.example.operations.BasicOperations;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        BasicOperations basic = new BasicOperations();
        float num1 = 10.5f;
        float num2 = 9.5f;

        float add = basic.add(num1, num2);
        float sub  = basic.subtract(num1, num2);
        float mult = basic.multiplication(num1, num2);
        float div = basic.division(num1, num2);

        System.out.println("Add " + add);
        System.out.println("Subtract " + sub);
        System.out.println("Multiplication " + mult);
        System.out.println("Division " + div);

    }
}
