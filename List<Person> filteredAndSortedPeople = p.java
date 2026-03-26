List<Person> filteredAndSortedPeople = people.stream()
                .filter(person -> person.getAge() > 28) // Filter: keep only people older than 28
                .sorted(Comparator.comparing(Person::getAge)) // Sort: by age in ascending order
                .collect(Collectors.toList()); // Collect the results into a new List
