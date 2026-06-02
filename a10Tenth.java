package exploringCollectors.a01;

import java.util.List;
import java.util.stream.Collectors;

public class a10Tenth {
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
        List<Integer> numbers = List.of(1,2,3);

        //one-to-one function
        System.out.println(numbers.stream()
                .map(e -> e * 2) //one-to-one function
                .collect(Collectors.toList()));
        //Stream<T>.map(f11) ==> Stream<R>

        //one-to-many function
        System.out.println(numbers.stream()
                .map(e -> List.of(e-1, e+1)) //one-to-one function
                .collect(Collectors.toList()));
        //Stream<T>.map(f1n) ==> Stream<List<R>>

        //one-to-many function
        System.out.println(numbers.stream()
                .flatMap(e -> List.of(e-1, e+1).stream()) //one-to-one function
                .collect(Collectors.toList()));
        //Stream<T>.flatMap(f1n) ==> Stream<R>
    }
}
