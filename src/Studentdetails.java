import java.util.Scanner;
import java.util.TreeMap;

public class Studentdetails {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TreeMap<Integer, String> s1 = new TreeMap<>();

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Student Name:");
            String name = input.nextLine();

            System.out.print("Enter Roll Number:");
            int roll = input.nextInt();
            input.nextLine(); // consume newline

            s1.put(roll, name);
        }

        System.out.println("Student Roll Numbers:" + s1.keySet());
    }
}
