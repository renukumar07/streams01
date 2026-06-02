package exploringCollectors.a01;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class a03Third {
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
        //Map with name as key and age as value
//        Map<String, Integer> nameAndAge = new HashMap<>();
//        for(Person person: createPeople()){
//            nameAndAge.put(person.name(), person.age());
//        }
//        System.out.println(nameAndAge);

        System.out.println(createPeople().stream()
                .collect(Collectors.toMap(
                        Person::name,
                        Person::age
                )));
    }
}
