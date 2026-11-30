package com.example.employees;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

public class BigData {
    record Person(String firstName, String lastName, long salary, String state, char gender) {}

    public static void main(String[] args) {
        try(Stream<String> lines = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
//            long total = lines.skip(1)
//                    //.parallel()
//                    .map(s -> s.split(","))
//                    .map(a -> new Person (a[2], a[4], Long.parseLong(a[25]), a[32]))
//                    .collect(summingLong(Person::salary));
//            Map<String, Map<Character, String>> result = lines.skip(1)
//                    //.limit(10)
//                    .map(s -> s.split(","))
//                    .map(a -> new Person(a[2], a[4], Long.parseLong(a[25]), a[32],
//                            a[5].strip().charAt(0)))
//                    .collect(groupingBy(Person::state, TreeMap::new,
//                            groupingBy(Person::gender, TreeMap::new,
//                                    collectingAndThen(summingLong(Person::salary),
//                                            NumberFormat.getCurrencyInstance(Locale.US)::format))));
//            //System.out.println(result);
//            result.forEach((state, salary) ->
//                    System.out.printf("%s -> %s%n", state, salary));
//            long endTime = System.currentTimeMillis();
//            System.out.println(endTime - startTime);
            //System.out.printf("$%,d.00%n", total);
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 3.1 on Streams API
        int sum = IntStream.of(10, 9, 7, 5, 2)
                .sum();
        System.out.println(sum);
        OptionalDouble average = IntStream.of(10, 9, 7, 5, 2)
                .average();
        System.out.println(average.getAsDouble());
        OptionalInt max = IntStream.of(10, 9, 7, 5, 2)
                .max();
        System.out.println(max.getAsInt());
        OptionalInt min = IntStream.of(10, 9, 7, 5, 2)
                .min();
        System.out.println(min.getAsInt());
        long count = IntStream.of(10, 9, 7, 5, 2)
                .count();
        System.out.println(count);

        sum = IntStream.empty()
                .sum();
        System.out.println(sum);
        average = IntStream.of()
                .average();
        System.out.println(average.orElse(0.00));
        max = IntStream.of()
                .max();
        System.out.println(max.orElse(0));
        min = IntStream.of()
                .min();
        System.out.println(min.orElse(0));
        count = IntStream.empty()
                .count();
        System.out.println(count);

        //Exercise 3.2 on Streams API
        int result = IntStream.rangeClosed(1, 10)
                .reduce(1, (a, b) -> a * b);
        System.out.println("Exercise 3.2 on Streams API" + result);
        List<Integer> sal = List.of(20000, 35000, 56000);
        int minSal = sal.stream()
                .reduce(Integer.MAX_VALUE, Integer::min);
        System.out.println(minSal);

        //Exercise 3.3 on Streams API
        System.out.println("Exercise 3.3 on Streams API");
        result = IntStream.rangeClosed(1, 100)
                .reduce(10, Integer::sum);
        System.out.println(result);
        result = IntStream.rangeClosed(1, 100)
                .parallel()
                .reduce(10, Integer::sum);
        System.out.println(result);

        //Exercise 3.4 on Streams API
        String output = Stream.of("Tom", "Jerry", "Mary")
                .collect(Collectors.collectingAndThen(
                        Collectors.joining(", "),
                        str -> {
                            int lastComma = str.lastIndexOf(", ");
                            return lastComma != -1
                                    ? str.substring(0, lastComma) + " and" +
                                    str.substring(lastComma + 1)
                                    : str;
                        }
                ));
        System.out.println(output);

        //Exercise 3.5, 3.6 on Streams API
        try(Stream<String> lines2 = Files.lines(Path.of("D:/HR5m.csv"))) {
            long startTime = System.currentTimeMillis();
            long total = lines2.skip(1)
                    .limit(20)
                    .map(s -> s.split(","))
                    .count();
            System.out.println(total);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try(Stream<String> lines3 = Files.lines(Path.of("D:/HR5m.csv"))) {
            long startTime = System.currentTimeMillis();
            long total = lines3.skip(1)
                    .limit(20)
                    //.parallel()
                    .map(s -> s.split(","))
                    .mapToLong(a -> Long.parseLong(a[25]))
                    .sum();
            long endTime = System.currentTimeMillis();
            System.out.println("Time " + (endTime - startTime));

            System.out.printf("$%,d.00%n", total);
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 3.7 on Streams API
        try(Stream<String> lines4 = Files.lines(Path.of("D:/HR5m.csv"))) {
            long startTime = System.currentTimeMillis();
            Map<String, Double> avgForState = lines4.skip(1)
                    .limit(20)
                    .map(s -> s.split(","))
                    .map(a -> new Person(a[2], a[4], Long.parseLong(a[25]),
                            a[32], a[5].strip().charAt(0)))
                    .collect(groupingBy(
                            Person::state,
                            TreeMap::new,
                            averagingLong(Person::salary)
                    ));
            long endTime = System.currentTimeMillis();
            System.out.println("Time " + (endTime - startTime));

            System.out.println(avgForState);
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 3.8 on Streams API
        try(Stream<String> lines5 = Files.lines(Path.of("D:/HR5m.csv"))) {
            long startTime = System.currentTimeMillis();
            Map<String, Long> peopleForState = lines5.skip(1)
                    .limit(20)
                    .map(s -> s.split(","))
                    .map(a -> new Person(a[2], a[4], Long.parseLong(a[25]),
                            a[32], a[5].strip().charAt(0)))
                    .collect(groupingBy(
                            Person::state,
                            counting()
                    ));
            peopleForState.entrySet()
                    .stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .limit(5)
                    .forEach(entry -> System.out.printf("%s -> %,d%n",
                            entry.getKey(), entry.getValue()));
            long endTime = System.currentTimeMillis();
            System.out.println("Time " + (endTime - startTime));

            //System.out.println(peopleForState);
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 3.9 on Streams API
        try(Stream<String> lines6 = Files.lines(Path.of("D:/HR5m.csv"))) {
            long startTime = System.currentTimeMillis();
            var countForStateAndGender = lines6.skip(1)
                    .limit(20)
                    .map(s -> s.split(","))
                    .map(a -> new Person(a[2], a[4], Long.parseLong(a[25]),
                            a[32], a[5].strip().charAt(0)))
                    .collect(groupingBy(
                            Person::state,
                            TreeMap::new,
                            groupingBy(
                                    Person::gender,
                                    TreeMap::new,
                                    counting()
                            )
                    ));
            countForStateAndGender.forEach((state, gender) ->
                    System.out.printf("%s -> %s%n",
                            state, gender));
            long endTime = System.currentTimeMillis();
            System.out.println("Time " + (endTime - startTime));

            //System.out.println(peopleForState);
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 3.10 on Streams API
        try(Stream<String> lines7 = Files.lines(Path.of("D:/HR5m.csv"))) {
            long startTime = System.currentTimeMillis();
            var sumSal = lines7.skip(1)
                    .limit(20)
                    .map(s -> s.split(","))
                    .map(a -> new Person(a[2], a[4], Long.parseLong(a[25]),
                            a[32], a[5].strip().charAt(0)))
                    .collect(groupingBy(
                            Person::state,
                            TreeMap::new,
                            groupingBy(
                                    Person::gender,
                                    TreeMap::new,
                                    summingLong(Person::salary)
                            )
                    ));
            NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
            sumSal.forEach((state, gender) -> {
                        System.out.println(state + ": ");
                        gender.forEach((gen, sum1) ->
                                System.out.printf("%c -> %s%n", gen, currency.format(sum1)));
                    });
            long endTime = System.currentTimeMillis();
            System.out.println("Time " + (endTime - startTime));

            //System.out.println(peopleForState);
        } catch (IOException e) {
            e.printStackTrace();
        }





    }
}
