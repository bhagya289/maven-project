package com.yit.demo;

public class App {

    // method used in your test
    public int add(int a, int b) {
        return a + b;
    }

    // main method to run the program
    public static void main(String[] args) {
        App app = new App();
        int result = app.add(2, 3);
        System.out.println("Result = " + result);
    }
}