class StudentClass {
    String name;
    int rollno;
    String dept;

    // constructor
    StudentClass(String name, int rollno, String dept) {
        this.name = name;
        this.rollno = rollno;
        this.dept = dept;
    }

    // override toString()
    @Override
    public String toString() {
        return "Name: " + name + ", Roll No: " + rollno + ", Dept: " + dept;
    }
}

public class Student {
    public static void main(String[] args) {
        StudentClass s1 = new StudentClass("Abhijit", 101, "CSE-DS");
        System.out.println(s1);
    }
}
