package com.example.employees;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.Comparator.comparing;

public class StreamsStuff {
    static String peopleText = """
            Flintstone0, Fred0, 1/1/1900, Programmerzzz, {locpd=2000,yoe=10,iq=140}
            Flintstone, Fred, 1/1/1900, Programmer, {locpd=2000,yoe=10,iq=140}
            Flintstone2, Fred2, 1/1/1900, Programmer, {locpd=1300,yoe=14,iq=100}
            Flintstone3, Fred3, 1/1/1900, Programmer, {locpd=2300,yoe=8,iq=105}
            Flintstone4, Fred4, 1/1/1900, Programmer, {locpd=1630,yoe=3,iq=115}
            Flintstone5, Fred5, 1/1/1900, Programmer, {locpd=5,yoe=10,5=100}
            Rubble, Barney, 2/2/1905, Manager, {orgSize=300,dr=10}
            Rubble2, Barney2, 2/2/1905, Manager, {orgSize=100,dr=4}
            Rubble3, Barney3, 2/2/1905, Manager, {orgSize=200,dr=2}
            Rubble4, Barney4, 2/2/1905, Manager, {orgSize=500,dr=8}
            Rubble5, Barney5, 2/2/1905, Manager, {orgSize=175,dr=20}
            Flintstone, Wilma, 3/3/1910, Analyst, {projectCount=3}
            Flintstone2, Wilma2, 3/3/1910, Analyst, {projectCount=4}
            Flintstone3, Wilma3, 3/3/1910, Analyst, {projectCount=5}
            Flintstone4, Wilma4, 3/3/1910, Analyst, {projectCount=6}
            Flintstone5, Wilma5, 3/3/1910, Analyst, {projectCount=9}
            Rubble, Betty, 4/4/1915, CEO, {avgStockPrice=300}
            """;

    public static void main(String[] args) {
        peopleText.lines()
                .map(Employee::createEmployee)
                .forEach(System.out::println);

        //Exercise 1.1 Streams API
        System.out.println("Exercise 1.1 Streams API");
        peopleText.lines()
                .forEach((String s) -> {
                    System.out.println(s);
                });
        peopleText.lines()
                .forEach(s -> System.out.println(s));
        peopleText.lines()
                .forEach(System.out::println);

        //Exercise 1.2 Streams API
        System.out.println("Exercise 1.2 Streams API");
        peopleText.lines()
                .map(Employee::createEmployee)
                .forEach(System.out::println);

        //Exercise 1.4 Streams API
        Stream<String> s = Stream.empty();
        s.count();
        //s.count(); // IllegalStateException

        //Exercise 1.5 Streams API
        System.out.println("Exercise 1.5 Streams API");
        List<String> listExFive = List.of("one", "two", "three", "four", "five");
        listExFive.stream()
                .map(String::length)
                .forEach(System.out::println);
        listExFive.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        //Exercise 1.6 Streams API
        record Book(String title, int year){};
        Stream.of(new Book("Book1", 1996), new Book("Book2", 1998),
                new Book("Book3", 2001), new Book("Book4", 2003),
                new Book("Book5", 1990))
                .filter(b -> b.year() > 2000)
                .forEach(System.out::println);

        //Exercise 1.7 Streams API
        IntStream.range(10, 21)
                .forEach(System.out::println);
        IntStream.rangeClosed(10, 20)
                .forEach(System.out::println);
        int sum = IntStream.rangeClosed(1, 1000)
                .sum();
        System.out.println(sum);

        //Exercise 1.8 Streams API
        System.out.println("Exercise 1.8 Streams API");
        IntStream.rangeClosed(1, 5)
                .mapToObj(String::valueOf)
                .map(str -> str.concat("-"))
                .forEach(System.out::print);
        System.out.println();
        IntStream.rangeClosed(1, 5)
                .boxed()
                .map(n -> n + "-")
                .forEach(System.out::print);
        System.out.println();

        //Exercise 1.10 Streams API
        try(Stream<String> lines = Files
                .lines(Path.of("D:\\Projects\\Employees\\src\\main\\java\\com" +
                        "\\example\\employees\\employees.txt"))) {
            lines.map(Employee::createEmployee)
                    .forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
        }

        // The second lecture on Stream API
        peopleText.lines()
                .map(Employee::createEmployee)
                .forEach(System.out::println);
        sum = peopleText.lines()
                .map(Employee::createEmployee)
                .filter(Employee.class::isInstance)
                .map(e -> (Employee) e)
                .filter(e -> e.getSalary() > 0)
                .distinct()
                .sorted(comparing(Employee::getLastName)
                        .thenComparing(Employee::getFirstName)
                        .thenComparingInt(Employee::getSalary)
                        .reversed())
                .mapToInt(StreamsStuff::showEmpAndGetSalary)
                .sum();
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println(currencyInstance.format(sum));

        Set<Employee> employeesSet = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .filter(e -> e.getSalary() > 0)
                .collect(Collectors.toSet());

        peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .map(Employee::getFirstName)
                .map(firstName -> firstName.split(""))
                .flatMap(Arrays::stream)
                .map(String::toLowerCase)
                .distinct()
                .forEach(System.out::print);

        System.out.println();
        boolean allOver3k = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .allMatch(e -> e.getSalary() > 3000);
        System.out.println(allOver3k);

        //Exercise 2.1 on Streams API
        System.out.println("Exercises on Streams API");
        sum = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .mapToInt(Employee::getSalary)
                .sum();
        NumberFormat formatCur = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println(formatCur.format(sum));

        //Exercise 2.2 on Streams API
        sum = peopleText.lines()
                .map(Employee::createEmployee)
                .mapToInt(IEmployee::getSalary)
                .sum();
        System.out.println(formatCur.format(sum));
        // The second way is in Exercise 2.1

        //Exercise 2.3 on Streams API
        OptionalInt optionalInt = peopleText.lines()
                .map(Employee::createEmployee)
                .mapToInt(IEmployee::getSalary)
                .max();
        System.out.println(formatCur.format(optionalInt.orElse(0)));
        OptionalDouble optionalDouble = peopleText.lines()
                .map(Employee::createEmployee)
                .mapToInt(IEmployee::getSalary)
                .average();
        System.out.println(formatCur.format(optionalDouble.orElse(0.0)));

        //Exercise 2.4 on Streams API
        System.out.println("Exercise 2.4 on Streams API");
        peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .map(e -> (Employee) e)
                .sorted(comparing(Employee::getSalary)
                        .reversed())
                .forEach(System.out::println);
        System.out.println();
        peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .map(e -> (Employee) e)
                .sorted(comparing(Employee::getFirstName)
                        .thenComparing(Employee::getLastName))
                .forEach(System.out::println);
        System.out.println();
        peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .map(e -> (Employee) e)
                .sorted(comparing(Employee::getLastName)
                        .reversed()
                        .thenComparing(Employee::getFirstName))
                .forEach(System.out::println);

        //Exercise 2.5 on Streams API
        System.out.println("Exercise 2.5 on Streams API");
        peopleText.lines()
                .map(Employee::createEmployee)
                .distinct()
                .forEach(System.out::println);
        System.out.println();
        employeesSet = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .collect(Collectors.toSet());
        employeesSet.forEach(System.out::println);
        System.out.println();

        //Exercise 2.6 on Streams API
        Predicate<Employee> isProgrammer = e -> e instanceof Programmer;
        Predicate<Employee> isDummy = e -> e.getSalary() == 0;
        Predicate<Employee> earnsOver5k = e -> e.getSalary() > 5000;
        peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .filter(isProgrammer.and(isDummy.negate()).and(earnsOver5k))
                .forEach(System.out::println);
        System.out.println();

        //Exercise 2.7 on Streams API
        peopleText.lines()
                .filter(str -> str.contains("Manager"))
                .map(Employee::createEmployee)
                .forEach(System.out::println);

        //Exercise 2.8 on Streams API
        peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .map(Employee::getLastName)
                .map(lastName -> lastName.split(""))
                .flatMap(Arrays::stream)
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .forEach(System.out::print);
        System.out.println();

        //Exercise 2.9 on Streams API
        List<List<String>> groups = List.of(List.of("a", "b"), List.of("c"), List.of("d", "e"));
        groups.stream()
                .flatMap(List::stream)
                .forEach(System.out::println);
        System.out.println();

        //Exercise 2.10 on Streams API
        boolean allOver1m = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .anyMatch(e -> e.getSalary() > 1_000_000);
        System.out.println(allOver1m);
        boolean atLeast2500 = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .filter(e -> e.getSalary() > 0)
                .allMatch(e -> e.getSalary() >= 2500);
        System.out.println(atLeast2500);
        boolean noNull = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .noneMatch(e -> e.getSalary() == 0);
        System.out.println(noNull);

        //Exercise 2.11 on Streams API
        Optional<Employee> optEmp = peopleText.lines()
                .map(Employee::createEmployee)
                .map(Employee.class::cast)
                .filter(e -> e.getSalary() > 2_000_000)
                .findFirst();
        String name2 = optEmp
                .map(Employee::getLastName)
                .orElse("No such employee");
        System.out.println(name2);

        //The third lecture on Streams API
        String output = Stream.of("Tom", "Jerry", "Mary", "Sam")
                .reduce((a, b) -> a.toUpperCase().concat("_")
                        .concat(b.toUpperCase()))
                .orElse("");
        System.out.println(output);
        output = Stream.of("Tom", "Jerry", "Mary", "Sam")
                .map(String::toUpperCase)
                .collect(Collectors.joining("_"));
        System.out.println(output);



    }

    //Exercise 1.9 Streams API
    public static Stream<String> nameStream(String name) {
        return Stream.ofNullable(name);
    }

    public static int showEmpAndGetSalary(IEmployee e) {
        System.out.println(e);
        return e.getSalary();
    }

}
