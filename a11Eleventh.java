package exploringCollectors.a01;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class a11Eleventh {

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
                .map(Person::name)
                .flatMap(name -> Stream.of(name.split("")))
                .collect(Collectors.toList())
        );

        System.out.println(people.stream()
                .collect(Collectors.groupingBy(Person::age,
                        Collectors.mapping(p->p.name().split(""),
                                Collectors.toList())
                ))
        );

        System.out.println(people.stream()
                .collect(Collectors.groupingBy(Person::age,
                        Collectors.mapping(p->Stream.of(p.name().split("")),
                                Collectors.toList())
                ))
        );

        System.out.println(people.stream()
                .collect(Collectors.groupingBy(Person::age,
                        Collectors.flatMapping(p->Stream.of(p.name().split("")),
                                Collectors.toList())
                ))
        );

        System.out.println(people.stream()
                .collect(Collectors.groupingBy(Person::age,
                        Collectors.flatMapping(p->Stream.of(p.name().split("")),
                                Collectors.toSet())
                ))
        );

        System.out.println(people.stream()
                .collect(Collectors.groupingBy(Person::age,
                        Collectors.mapping(p->p.name().toUpperCase(),
                                Collectors.flatMapping(name->Stream.of(name.split("")),
                                Collectors.toSet())
                )))
        );
    }
}
