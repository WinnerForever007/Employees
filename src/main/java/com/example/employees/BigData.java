package com.example.employees;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

public class BigData {
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern(("M/d/yyyy"));
    private static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.US);

    record Person(String firstName, String lastName, long salary, String state, char gender) {}
    record Person2(String firstName, String lastName, BigDecimal salary, String state, char gender) {}
    record Person3(String firstName, String lastName, BigDecimal salary,
                   String state, char gender,
                   LocalDate birthDate, LocalTime birthTime) {
        public long getAge() {
            return Period.between(birthDate, LocalDate.now()).getYears();
        }

        public String getDobAsText() {
            return DATE_FORMATTER.format(birthDate);
        }

        public LocalDateTime getCompleteDob() {
            return LocalDateTime.of(birthDate, birthTime);
        }
    }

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

        //Exercise 3.1 on Stream API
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

        //Exercise 3.2 on Stream API
        int result = IntStream.rangeClosed(1, 10)
                .reduce(1, (a, b) -> a * b);
        System.out.println("Exercise 3.2 on Streams API" + result);
        List<Integer> sal = List.of(20000, 35000, 56000);
        int minSal = sal.stream()
                .reduce(Integer.MAX_VALUE, Integer::min);
        System.out.println(minSal);

        //Exercise 3.3 on Stream API
        System.out.println("Exercise 3.3 on Streams API");
        result = IntStream.rangeClosed(1, 100)
                .reduce(10, Integer::sum);
        System.out.println(result);
        result = IntStream.rangeClosed(1, 100)
                .parallel()
                .reduce(10, Integer::sum);
        System.out.println(result);

        //Exercise 3.4 on Stream API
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

        //Exercise 3.5, 3.6 on Stream API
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

        //Exercise 3.7 on Stream API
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

        //Exercise 3.8 on Stream API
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

        //Exercise 3.9 on Stream API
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

        //Exercise 3.10 on Stream API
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


        //The fourth lecture on Stream API
        try(Stream<String> lines8 = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
            Map<String, Map<Character, String>> result2 = lines8.skip(1)
                    .limit(10)
                    .map(s -> s.split(","))
                    .map(a -> new Person2(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0)))
                    .collect(groupingBy(Person2::state, TreeMap::new,
                            groupingBy(Person2::gender, TreeMap::new,
                                    collectingAndThen(
                                            reducing(BigDecimal.ZERO, Person2::salary,
                                                    (a, b) -> a.add(b)),
                                            NumberFormat.getCurrencyInstance(Locale.US)::format))));
        } catch (IOException e) {
            e.printStackTrace();
        }

        try(Stream<String> lines9 = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
            Map<Boolean, List<Person2>> result2 = lines9.skip(1)
                    .limit(10)
                    .map(s -> s.split(","))
                    .map(a -> new Person2(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0)))
                    .collect(partitioningBy(p -> p.gender() == 'F'));
            System.out.println(result2);
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 4.1 on Stream API
        System.out.println("The fourth lecture on Stream API");
        double d = 0.0;
        for(int i = 0; i < 10; i++) {
            d += 0.10;
        }
        System.out.println(d);
        BigDecimal bd = new BigDecimal("0.0");
        BigDecimal increment = new BigDecimal("0.1");
        for(int i = 0; i < 10; i++) {
            bd = bd.add(increment);
        }
        System.out.println(bd);

        //Exercise 4.2 on Stream API
        try(Stream<String> lines8 = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
            Map<String, String> result2 = lines8.skip(1)
                    .limit(10)
                    .map(s -> s.split(","))
                    .map(a -> new Person2(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0)))
                    .collect(groupingBy(Person2::state,
                            collectingAndThen(reducing(BigDecimal.ZERO, Person2::salary,
                                    BigDecimal::add),
                                    NumberFormat.getCurrencyInstance(Locale.US)::format)));
            System.out.println((result2));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 4.3 on Stream API
        try(Stream<String> lines8 = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
            Map<String, String> result2 = lines8.skip(1)
                    .limit(10)
                    .map(s -> s.split(","))
                    .map(a -> new Person2(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0)))
                    .collect(groupingBy(Person2::state,
                            collectingAndThen(reducing(BigDecimal.ZERO, Person2::salary,
                                            BigDecimal::max),
                                    NumberFormat.getCurrencyInstance(Locale.US)::format)));
            System.out.println((result2));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 4.4 on Stream API
        try(Stream<String> lines8 = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
            Map<Boolean, Long> result2 = lines8.skip(1)
                    .limit(10)
                    .map(s -> s.split(","))
                    .map(a -> new Person2(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0)))
                    .collect(partitioningBy(p -> p.salary()
                            .compareTo(new BigDecimal("100000.0")) > 0,
                            counting()));
            System.out.println((result2));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 4.5 on Stream API
        try(Stream<String> lines8 = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
            Map<Boolean, Long> result2 = lines8.skip(1)
                    .limit(10)
                    .map(s -> s.split(","))
                    .map(a -> new Person2(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0)))
                    .collect(partitioningBy(p -> p.salary()
                                    .compareTo(new BigDecimal("0")) < 0,
                            counting()));
            System.out.println((result2));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 4.6 on Stream API
        try(Stream<String> lines8 = Files.lines(Path.of("D:/HR5m.csv"))) {
            /*lines.limit(2)
                    .forEach(System.out::println);*/
            long startTime = System.currentTimeMillis();
            Map<Boolean, Map<String, BigDecimal>> result2 = lines8.skip(1)
                    .limit(10)
                    .map(s -> s.split(","))
                    .map(a -> new Person2(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0)))
                    .collect(partitioningBy(p -> p.gender() == 'F',
                                    groupingBy(Person2::state,
                                            collectingAndThen(
                                                    reducing(
                                                            BigDecimal.ZERO,
                                                            Person2::salary,
                                                            BigDecimal::add
                                                    ),
                                                    s -> s.compareTo(BigDecimal.ZERO) == 0 ?
                                                            BigDecimal.ZERO : s.divide(BigDecimal.valueOf(10),
                                                    2, java.math.RoundingMode.HALF_UP)
                                            )
                                            )));
            System.out.println((result2));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 4.8 on Stream API
        System.out.println("Exercise 4.8 on Stream API");
        String str1 = "the cat and the hat and the bat";
        List<String> listOfWords = new ArrayList<>(List.of(str1.split(" ")));
        Set<String> countSet = new HashSet<>(listOfWords);
        Map<String, Integer> countMap = new HashMap<>();
        for(String word : countSet) {
            countMap.put(word, 0);
        }
        for(String word : listOfWords) {
            if(countMap.containsKey(word)) {
                countMap.put(word, countMap.get(word) + 1);
            }
        }
        countMap.forEach((k, v) -> System.out.println(k + " " + v));
        System.out.println();

        Map<String, Long> wordCounts = new TreeMap<>();
        for(String word : listOfWords) {
            wordCounts.compute(word, (k, v) -> v == null ? 1 : v + 1);
        }
        wordCounts.forEach((k, v) -> System.out.println(k + " " + v));
        System.out.println();

        for(String word : listOfWords) {
            wordCounts.merge(word, 1L, Long::sum);
        }
        wordCounts.forEach((k, v) -> System.out.println(k + " " + v));
        System.out.println();



        //Exercise 4.9 on Stream API
        Map<Character, List<String>> result3 = new TreeMap<>();
        List<String> words = List.of("apple", "avocado", "banana", "blueberry", "cherry");
        for(String word : words) {
            result3.computeIfAbsent(word.charAt(0), k -> new ArrayList<>()).add(word);
        }
        words = new ArrayList<>(List.of("apple", "avocado", "banana", "blueberry", "cherry"));
        result3 = words.stream()
                .collect(groupingBy(
                        word -> word.charAt(0),
                        TreeMap::new,
                        toList()));
        result3.forEach((letter, list) -> System.out.println(letter + " " + list));

        //Exercise 4.10 on Stream API
        List<String> modList = new ArrayList<>(List.of("abc", "BcA", "DFgg", "fgdfg1", "123sdfsd"));
        modList.replaceAll(String::toUpperCase);
        modList.removeIf(str -> str.length() < 4);
        modList.forEach(System.out::println);


        //The second lecture on Leftovers

        try(Stream<String> lines = Files.lines(Path.of("D:/HR5m.csv"))) {
            lines.skip(1)
                    .limit(20)
                    .map(s -> s.split(","))
                    .map(a -> new Person3(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0),
                            LocalDate.parse(a[10], DateTimeFormatter.ofPattern("M/d/yyyy")),
                            LocalTime.parse(a[11], DateTimeFormatter
                                    .ofPattern("hh:mm:ss a", Locale.US))))
                    .forEach(p -> System.out.printf("%s, %s, %s - %d%n",
                            p.lastName(), p.firstName(), p.birthDate(), p.getAge()));
        } catch (IOException e) {
            e.printStackTrace();
        }

        //Exercise 2.9 on Leftovers
        try(Stream<String> lines = Files.lines(Path.of("D:/HR5m.csv"))) {
            OptionalDouble averageAge = lines.skip(1)
                    //.limit(20)
                    .map(s -> s.split(","))
                    .map(a -> new Person3(a[2], a[4], new BigDecimal(a[25]), a[32],
                            a[5].strip().charAt(0),
                            LocalDate.parse(a[10], DateTimeFormatter.ofPattern("M/d/yyyy")),
                            LocalTime.parse(a[11], DateTimeFormatter
                                    .ofPattern("hh:mm:ss a", Locale.US))))
                    .mapToLong(Person3::getAge)
                    .average();
            System.out.println(averageAge.getAsDouble());
        } catch (IOException e) {
            e.printStackTrace();
        }



    }
}
