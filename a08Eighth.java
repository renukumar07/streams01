package exploringCollectors.a01;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.maxBy;

public class a08Eighth {
    public static List<Person> createPeople() {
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
                .map(Person::age)
                .reduce(0, (total, age)->total+age));

        System.out.println(people.stream()
                .mapToInt(Person::age)
                .sum());

        System.out.println(people.stream()
                .mapToInt(Person::age)
                .max());

        System.out.println(people.stream()
                .mapToInt(Person::age)
                .min());

        System.out.println(people.stream()
                .collect(maxBy(comparing(Person::age))));

        System.out.println(people.stream()
                .max(comparing(Person::age)));

        System.out.println(people.stream()
                .collect(Collectors.minBy(comparing(Person::age))));

        System.out.println(people.stream()
                .min(comparing(Person::age)));


        //

        String result = people.stream()
                .collect(collectingAndThen(maxBy(comparing(Person::age)),
                        person->person.map(Person::name).orElse("")

                        ));
        System.out.println(result);

    }
}
