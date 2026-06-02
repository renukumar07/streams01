package exploringCollectors.a01;

import java.util.List;
import java.util.stream.Collectors;

public class a06Sixth {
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
//        List<Person> evenAged = people.stream()
//                .filter(p -> p.age() % 2 == 0)
//                .collect(Collectors.toList());
//        System.out.println(evenAged);
//
//        List<Person> oddAged = people.stream()
//                .filter(p -> p.age() % 2 != 0)
//                .collect(Collectors.toList());
//        System.out.println(oddAged);

        System.out.println(people.stream()
                .collect(Collectors.partitioningBy(p -> p.age() % 2 == 0)));

    }
}
