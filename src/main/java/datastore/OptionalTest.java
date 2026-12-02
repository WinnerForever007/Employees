package datastore;

import java.time.Year;
import java.util.*;

public class OptionalTest {
    public static void main(String[] args) {
        String msg = "Hello";
        String msg2 = null;
        Optional<String> optMsg2 = Optional.ofNullable(msg2);
        Optional<String> optMsg = Optional.of("Hello");
        System.out.println(optMsg);
        if(optMsg.isPresent()) {
            System.out.println(optMsg.get().toUpperCase());
        } else {
            System.out.println("There was nothing there");
        }
        String finalOutput = optMsg2.orElse("alternative").toUpperCase();

        record Car(String make, String model, String color, Year year) {}
        record Person(String firstName, String lastName, Optional<Car> car) {}

        Person p1 = new Person("Tom", "Thumb", Optional.of(new Car("Tesla",
                "X", "red", Year.of(2018))));
        Person p2 = new Person("Jerry", "Johnson", Optional.of(new Car("Tesla",
                "Y", "white", Year.of(2020))));
        Person p3 = null;
        Optional<Person> optPerson = Optional.ofNullable(p1);
        String name = optPerson
                .map(Person::firstName)
                .orElse("unknown first name");
        System.out.println(name);
        String make = Optional.ofNullable(p1)
                .flatMap(Person::car)
                .map(Car::make)
                .orElse("make unknown");

        //Exercise 1.10 on Leftovers
        Optional<Integer> intOpt1 = Optional.of(3);
        Optional<Integer> intOpt2 = null;
        intOpt1.orElse(printSomething());
        intOpt1.orElseGet(OptionalTest::printSomething);

        //Exercise 1.11 on Leftovers
        String carYear = Optional.ofNullable(p1)
                .flatMap(Person::car)
                .map(Car::year)
                .map(Year::toString)
                .orElse("no car");
        System.out.println(carYear);
        Person p4 = new Person("Tom", "Thumb", Optional.empty());
        carYear = Optional.ofNullable(p4)
                .flatMap(Person::car)
                .map(Car::year)
                .map(Year::toString)
                .orElse("no car");
        System.out.println(carYear);
        carYear = Optional.ofNullable(p3)
                .flatMap(Person::car)
                .map(Car::year)
                .map(Year::toString)
                .orElse("no car");
        System.out.println(carYear);

        //Exercise 1.12 on Leftovers
        System.out.println("Exercise 1.12 on Leftovers");
        List<Optional<String>> listOptStr = new ArrayList<>(List.of(Optional.empty(),
                Optional.of("123"), Optional.of("name1123")));
        listOptStr.stream().
                filter(Optional::isPresent)
                .map(Optional::get)
                .map(String::toUpperCase)
                .forEach(System.out::println);
        listOptStr.stream()
                .flatMap(Optional::stream)
                .map(String::toUpperCase)
                .forEach(System.out::println);


    }

    private static int printSomething() {
        System.out.println("Generating...");
        return 1;
    }

}
