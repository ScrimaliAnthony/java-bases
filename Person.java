public class Person {

    private final String name;
    private int age;

    public Person(String name, int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public String getAgeMessage() {
        String message;
        if (this.age == 1) {
            message = this.name + " is " + this.age + " year old";
        } else {
            message = this.name + " is " + this.age + " years old";
        }

        return message;
    }

    public void celebrateBirthday() {
        this.age++;
    }
}
