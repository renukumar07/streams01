package exploringCollectors.a01;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

public class a02Second {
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
        //get the list of names, in uppercase, of those who are older than 30.


        //Dont do this
        //List<String> namesOfOlderThan30 = new ArrayList<>();
//        createPeople().stream()
//                .filter(p -> p.age() > 30)
//                .map(Person::name)
//                .map(String::toUpperCase)
//                .forEach(namesOfOlderThan30::add);
//                //.reduce(new ArrayList<>(), (names, name)->)
//        System.out.println(namesOfOlderThan30);

//        List<String> namesOfOlderThan30 = createPeople().stream()
//                .filter(p -> p.age() > 30)
//                .map(Person::name)
//                .map(String::toUpperCase)
//                .reduce(new ArrayList<>(), (names, name)-> {
//                    names.add(name);
//                    return names;
//                }, (names1, names2) -> {
//                    names1.addAll(names2);
//                    return names1;
//                });
//        System.out.println(namesOfOlderThan30);

            List<String> namesOfOlderThan30 = createPeople().stream()
                    .filter(p -> p.age() > 30)
                    .map(Person::name)
                    .map(String::toUpperCase)
                    .collect(toList());
            System.out.println(namesOfOlderThan30);

        List<String> namesOfOlderThan301 = createPeople().stream()
                .filter(p -> p.age() > 30)
                .map(Person::name)
                .map(String::toUpperCase)
                .toList();
        System.out.println(namesOfOlderThan301);

        Set<String> namesOfOlderThan30Set = createPeople().stream()
                .filter(p -> p.age() > 30)
                .map(Person::name)
                .map(String::toUpperCase)
                .collect(Collectors.toSet());
        System.out.println(namesOfOlderThan30Set);

    }
}
