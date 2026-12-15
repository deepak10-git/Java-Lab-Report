import java.util.Scanner;

class Student {
    String usn, name;

    void accept(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        Student s2 = new Student();
        
        s1.accept(sc);
        s2.accept(sc);
        
        System.out.println("Student Details:");
        s1.display();
        s2.display();
        
        sc.close();
    }
}
