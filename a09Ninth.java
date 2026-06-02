package exploringCollectors.a01;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class a09Ninth {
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
        List<Person> people = createPeople();
        System.out.println(people.stream()
                .collect(groupingBy(Person::age))
        );

        System.out.println(people.stream()
                .collect(groupingBy(Person::age, counting()))
        );

        System.out.println(people.stream()
                .collect(groupingBy(Person::age, mapping(Person::name, toList())))
        );

        System.out.println(people.stream()
                .collect(groupingBy(Person::age,
                        mapping(Person::name, filtering(name -> name.length() > 4, toList()))))
        );
    }
}
