class User {
    protected String name;

    public User(String name) {
        this.name = name;
    }
}

class student extends User {
    private int fees;

    public student(String name, int fees) {
        super(name);          // Call parent constructor
        this.fees = fees;
    }

    @Override
    public String toString() {
        return "Student [Name=" + name + ", Fees=" + fees + "]";
    }
}

class Teacher extends User {
    private int salary = 2;

    public Teacher(String name, int salary) {
        super(name);          // Call parent constructor
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Teacher [Name=" + name + ", Salary=" + salary + "]";
    }
}

public class Inheritance {
    public static void main(String[] args) {
        student s = new student("Abhijit", 60000);
        Teacher t = new Teacher("Issac", 25000);

        System.out.println(s);
        System.out.println(t);
    }
}
