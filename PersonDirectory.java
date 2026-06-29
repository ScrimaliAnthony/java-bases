import java.util.ArrayList;

public class PersonDirectory { 
    private ArrayList<Person> people;
    
    public PersonDirectory() {
        this.people = new ArrayList<>();
    } 
    
    public void addPerson(Person person) {
        this.people.add(person);
    }

    public ArrayList<Person> getPeople() {
        return this.people;
    }

    public String[] messages() {
        String[] messages = new String[this.people.size()];

        for (int i = 0; i < this.people.size(); i++) {
            messages[i] = this.people.get(i).getAgeMessage();
        }

        return messages;
    }

    public void displayPeople() {
        for (Person person : this.people) {
            String message = person.getAgeMessage();
            System.out.println(message);
        }
    }

    public Person findPersonByName(String searchingName) {
        for (Person person : this.people) {
            if (person.getName().equals(searchingName)) {
                return person;
            }
        }

        return null;
    }
}