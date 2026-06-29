public class Main {
    
    public static void main(String[] args) {
        PersonDirectory personDirectory = new PersonDirectory();

        personDirectory.addPerson(new Person("Anthony", 21));
        personDirectory.addPerson(new Person("Axel", 31));
        personDirectory.addPerson(new Person("Andre", 51));
        
        String[] messages = personDirectory.messages();
        printLines(messages);

        Person foundPerson = personDirectory.findPersonByName("Anthony");
        if (foundPerson != null) {
            foundPerson.celebrateBirthday();
        } else {
            System.out.println("Person not found");
        }
                
        messages = personDirectory.messages();
        printLines(messages);
    }

    private static void printLines(String[] lines) {
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
