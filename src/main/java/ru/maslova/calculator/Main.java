package ru.maslova.calculator;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        int a = 20;
        int b = 10;
        System.out.println("Сложение: " + calculator.add(a, b));
        System.out.println("Вычитание: " + calculator.subtraction(a, b));
        System.out.println("Умножение: " + calculator.multiplication(a, b));
        System.out.println("Деление: " + calculator.division(a, b));
    }
}