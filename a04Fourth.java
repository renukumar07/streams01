package exploringCollectors.a01;

import java.util.List;
import java.util.stream.Collectors;

public class a04Fourth {
    public static List<Person> createPeople(){
        return List.of(
                new Person("Sara", 20),
                new Person("Nancy", 22),
                new Person("Bob", 20),
                new Person("Paula", 32),
                new Person("Paul", 32),
                new Person("Jack", 3),
                new Person("Bill", 72),
                new Person("Jill", 11)
        );
    }

    public static void main(String[] args) {
        List<Integer> ages = createPeople().stream()
                .map(Person::age)
                .collect(Collectors.toUnmodifiableList());
//        ages.add(99);
        System.out.println(ages);
        System.out.println(ages.getClass());
    }
}
