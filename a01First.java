package exploringCollectors.a01;

import java.util.List;

public class a01First {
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
        System.out.println("Printing Persons greater than age 30");
        createPeople().stream()
                .filter(p -> p.age() > 30)
                .forEach(System.out::println);
        System.out.println();
        System.out.println("Printing Names");
        createPeople().stream()
                .map(Person::name)
                .forEach(System.out::println);

        System.out.println("Reduce");
        int val = createPeople().stream()
                .map(Person::age)
                .reduce(0, (total, age) -> total + age);

        System.out.println("Value = "+val);

        System.out.println("Reduce another way");
        int val2 = createPeople().stream()
                .map(Person::age)
                .reduce(0, (total, age) -> Integer.sum(total, age));
        System.out.println("Value2 = "+val2);
        System.out.println("Reduce another way");
        int val3 = createPeople().stream()
                .map(Person::age)
                .reduce(0, Integer::sum);
        System.out.println("Value3 = "+val3);

    }
}
