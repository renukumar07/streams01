package exploringCollectors.a01;

import java.util.Comparator;
import java.util.List;

public class a12Twelfth {
    public static List<Person> createPeople(){
        return List.of(
                new Person("Sara", 20),
                new Person("Sara", 22),
                new Person("Bob", 20),
                new Person("Paula", 32),
                new Person("Paul", 32),
                new Person("Jack", 3),
                new Person("Jack", 72),
                new Person("Jill", 11)
        );
    }

    public static void main(String[] args) {
        System.out.println("One");
        System.out.println("-----");
        createPeople().stream()
                .forEach(System.out::println);

        System.out.println("Two");
        System.out.println("-----");
        createPeople().stream()
                .sorted(Comparator.comparing(Person::name))
                .forEach(System.out::println);

        System.out.println("Three");
        System.out.println("-----");
        createPeople().stream()
                .sorted(Comparator.comparing(Person::age))
                .forEach(System.out::println);

        System.out.println("Four");
        System.out.println("-----");
        createPeople().stream()
                .sorted(Comparator.comparing(Person::age).thenComparing(Person::name))
                .forEach(System.out::println);

        System.out.println("Four");
        System.out.println("-----");
        createPeople().stream()
                .sorted(Comparator.comparing(Person::age).thenComparing(Person::name).reversed())
                .forEach(System.out::println);
    }
}

