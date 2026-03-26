import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
1
public class StreamFilterSortExample {

    public static void main(String[] args) {

        List<Person> people = Arrays.asList(
                new Person("Alice", 30),
                new Person("Bob", 25),
                new Person("Charlie", 35),
                new Person("David", 25),
                new Person("Eve", 40)
        );

        // Filter people older than 28 and then sort them by age in ascending order
        List<Person> filteredAndSortedPeople = people.stream()
                .filter(person -> person.getAge() > 28) // Filter: keep only people older than 28
                .sorted(Comparator.comparing(Person::getAge)) // Sort: by age in ascending order
                .collect(Collectors.toList()); // Collect the results into a new List

        System.out.println("Filtered and Sorted People (by age ascending):");
        filteredAndSortedPeople.forEach(System.out::println);

        // Filter people with names starting with 'B' and then sort them by name in descending order
        List<Person> filteredAndSortedByNameDesc = people.stream()
                .filter(person -> person.getName().startsWith("B")) // Filter: names starting with 'B'
                .sorted(Comparator.comparing(Person::getName).reversed()) // Sort: by name in descending order
                .collect(Collectors.toList());

        System.out.println("\nFiltered and Sorted People (by name descending):");
        filteredAndSortedByNameDesc.forEach(System.out::println);
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
