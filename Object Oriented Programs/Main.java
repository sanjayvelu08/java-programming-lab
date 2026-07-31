import java.util.Scanner;

class Student {
    String name, id, dept;
    double[] marks = new double[3];

    void input(Scanner sc) {
        System.out.print("Enter Name, ID, Dept: ");
        name = sc.next(); id = sc.next(); dept = sc.next();
        System.out.print("Enter 3 marks: ");
        for(int i=0; i<3; i++) marks[i] = sc.nextDouble();
    }

    double getAvg() {
        return (marks[0] + marks[1] + marks[2]) / 3.0;
    }

    
    void display() {
        System.out.println(name + " (" + id + ") | Dept: " + dept + " | Avg: " + getAvg());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Student[] list = new Student[2];
        for(int i=0; i<2; i++) {
            list[i] = new Student();
            list[i].input(sc);
        }

        System.out.print("\nEnter Name or ID to search: ");
        String query = sc.next();
        
        for(Student s : list) {
            if(s.name.equalsIgnoreCase(query) || s.id.equalsIgnoreCase(query)) {
                System.out.print("Found: ");
                s.display();
            }
        }
        sc.close();
    }
}