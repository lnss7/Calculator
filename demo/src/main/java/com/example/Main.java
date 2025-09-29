package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("CALCULADORA:");
        Calculator calculator = new Calculator();
        int a = 10;
        int b = 5;
        System.out.println("Soma: " + calculator.add(a, b));
        System.out.println("Subtração: " + calculator.subtract(a, b));
        System.out.println("Multiplicação: " + calculator.multiply(a, b));
        System.out.println("Divisão: " + calculator.divide(a, b));
    }
}