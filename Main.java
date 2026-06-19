import java.util.ArrayList;

public class Main {
    
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Person("Anthony", 21));
        people.add(new Person("Axel", 31));
        people.add(new Person("Andre", 51));

        displayPeople(people);

        Person foundPerson = findPersonByName(people, "coucou");
        if (foundPerson != null) {
            foundPerson.celebrateBirthday();
        } else {
            System.out.println("Person not found");
        }

        displayPeople(people);
    }

    private static void displayPeople(ArrayList<Person> people) {
        for (Person person : people) {
            String message = person.getAgeMessage();
            System.out.println(message);
        }
    }

    private static Person findPersonByName(ArrayList<Person> people, String searchingName) {
        for (Person person : people) {
            if (person.getName().equals(searchingName)) {
                return person;
            }
        }

        return null;
    }
}
