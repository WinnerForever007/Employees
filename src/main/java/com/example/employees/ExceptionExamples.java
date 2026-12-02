package com.example.employees;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ExceptionExamples {
    public static void main(String[] args) {
        int num = 0;
        doSecondLevel(num);
        try(Stream<String> lines = Files.lines(Path.of("blah"))) {
            lines.forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("We were unable to open the file");
            e.printStackTrace();
        }

        //Exercises 1.1, 1.2, 1.5 on Leftovers
        int t = 10;
        int n = 0;
        int index = 8;
        String[] array = {"1", "2", "3", "4"};
        try {
            t = t / n;
            System.out.println(array[index]);
        } catch(ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage() + " " + e.getClass());
        } finally {
            System.out.println("finally for exercise 1");
        }

        //Exercise 1.3 on Leftovers
        a();

        //Exercise 1.4 on Leftovers
        try(Stream<String> lines = Files.lines(Path.of("12313212"))) {
            lines.forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("We were unable to open the file");
            //e.printStackTrace();
        }

        //Exercise 1.6 on Leftovers
        try {
            withdraw(200);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }


    }

    private static void doSecondLevel(int num) {
        String[] array = {"1", "2", "3"};
        try {
            System.out.println(array.length / num);
            System.out.println(array[2]);
        } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
            System.out.printf("Exception type: %s, message: %s%n", e.getClass(), e.getMessage());
            e.printStackTrace();
        }

        System.out.println("You made it to the end");
        System.out.println(array[2]);
    }

    //Exercise 1.3 on Leftovers
    private static void a() {
        b();
    }

    private static void b() {
        c(0);
    }

    private static void c(int num) {
        System.out.println(10 / num);
    }

    //Exercise 1.6 on Leftovers
    private static void withdraw(double amount) throws InsufficientFundsException {
        double balance = 150.0;
        if(amount > balance) {
            throw new InsufficientFundsException("Not enough amount");
        }
        balance = balance - amount;
    }

}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
