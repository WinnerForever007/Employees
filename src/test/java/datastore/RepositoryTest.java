package datastore;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Year;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void testSomeText() {
//        Repository repo = new Repository<>();
//        repo.save("house");
//        repo.save("tree");
//        repo.save("boat");
//        System.out.println(repo.findAll());

        record Person(String firstName, String lastName, Long id) implements
        Repository.IDable<Long> {}

        Repository<Person, Long> pRepo = new Repository<>();
        pRepo.save(new Person("Jake", "Johnson", 10L));
        pRepo.save(new Person("Mary", "Johnson", 20L));
        pRepo.save(new Person("Jerry", "Johnson", 30L));
        pRepo.findById(30L).ifPresent(System.out::println);
    }

    @Test
    void testEncrypt() {
        System.out.println(Repository.<String, String>encrypt("Hello", String::toUpperCase));
        System.out.println(Repository.<String, Integer>encrypt("World", String::hashCode));
    }

    @Test
    void testNewPersonRecord() {
        record Car(String make, String model, String color, Year year) {}
        record Person(String firstName, String lastName, Optional<Car> car, Long id)
        implements Repository.IDable<Long> {}
        Person p1 = new Person("Tom", "Thumb", Optional.of(new Car("Tesla",
                "X", "red", Year.of(2018))), 100L);
        Person p2 = new Person("Jerry", "Johnson", Optional.of(new Car("Tesla",
                "Y", "white", Year.of(2020))), 200L);

        Repository<Person, Long> repo = new Repository<>();
        repo.save(p1);
        repo.save(p2);

        String fName = repo.findById(200L)
                .map(Person::firstName)
                .orElse("first name not found");

        List<Optional<Person>> people = List.of(
                Optional.of(p1), Optional.of(p2)
        );
        people.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(Person::firstName)
                .forEach(System.out::println);
        Optional.ofNullable(p2).stream()
                .map(Person::firstName)
                .forEach(System.out::println);
        people.stream()
                .flatMap(Optional::stream)
                .map(Person::firstName)
                .forEach(System.out::println);

        repo.findById(200L).ifPresent(p -> System.out.println(p.firstName()));
        repo.findById(300L).ifPresentOrElse(
                p -> System.out.println(p.firstName()),
                () -> System.out.println("Nobody found"));
    }

    //Exercise 1.7 on Leftovers
    @Test
    void testGenericBox() {
        Box<String> boxOfStrings = new Box<>();
        Box<Integer> boxOfIntegers = new Box<>();
        boxOfIntegers.put(123);
        boxOfStrings.put("123");
        System.out.println(boxOfIntegers.get());
        System.out.println(boxOfStrings.get());
    }

    //Exercise 1.8 on Leftovers
    @Test
    void testBounds() {
        List<String> listOfStrings = List.of("156", "123", "234");
        List<Integer> listOfIntegers = List.of(456, 21, 4345, 1);
        String str = Repository.largest(listOfStrings);
        System.out.println(str);
        Integer wholeNumber = Repository.largest(listOfIntegers);
        System.out.println(wholeNumber);
    }

}