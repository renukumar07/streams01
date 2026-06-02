package exploringCollectors.a01;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class a05Fifth {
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
        //Create comma separated the names in uppercase of people older than 30.

//        for(Person person: createPeople()){
//            if(person.age()>30){
//                System.out.print(person.name().toUpperCase()+", ");
//            }
//        }
        System.out.println(createPeople().stream()
                .filter(p->p.age()>30)
                .map(Person::name)
                .map(String::toUpperCase)
                .collect(Collectors.joining(", "))
        );
    }
}
