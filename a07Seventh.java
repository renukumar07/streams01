package exploringCollectors.a01;

import java.util.*;
import java.util.stream.Collectors;

public class a07Seventh {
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

    public static void main2(String[] args) {
        List<Person> people = createPeople();
        //group the people based on their name
        Map<String, List<Person>> byName = new HashMap<>();
        for(Person person: people){
            List<Person> list = null;
            if(byName.containsKey(person.name())){
                list = byName.get(person.name());
            } else {
                list = new ArrayList<>();
                byName.put(person.name(), list);
            }
            list.add(person);
        }
        System.out.println(byName);

    }

    public static void main(String[] args) {
        List<Person> people = createPeople();
        Map<String, List<Person>> byName = people.stream()
                .collect(Collectors.groupingBy(Person::name));
        System.out.println(byName);

        people.stream()
                .forEach(System.out::println);

        people.stream()
                .map(Person::age)
                .forEach(System.out::println);

        Map<String, List<Integer>> ageByName = people.stream()
                .collect(Collectors.groupingBy(Person::name, Collectors.mapping(Person::age, Collectors.toList())));
        System.out.println(ageByName);

        Map<String, Set<Integer>> ageByNameSet = people.stream()
                .collect(Collectors.groupingBy(Person::name, Collectors.mapping(Person::age, Collectors.toSet())));
        System.out.println(ageByNameSet);

        Map<String, Long> countByName = people.stream()
                .collect(Collectors.groupingBy(Person::name, Collectors.counting()));
        System.out.println(countByName);

        Map<String, Integer> countByNameInt = people.stream()
                .collect(Collectors.groupingBy(Person::name,
                                                Collectors.collectingAndThen(Collectors.counting(),
                                                        Long::intValue)));
        System.out.println(countByNameInt);
    }
}
