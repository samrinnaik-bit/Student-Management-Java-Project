
package SPRINT1;

import java.util.ArrayList;
import java.util.Scanner;

class student {

    int id;
    String name;
    int age;

    public student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

public class SPRINT {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<student> students = new ArrayList<>();

        int choose = 0;

        do {

            System.out.println("Press 1 to add");
            System.out.println("Press 2 to update");
            System.out.println("Press 3 to exit");

            choose = sc.nextInt();

            switch(choose) {

            case 1:

                System.out.println("Enter the number of students you want to add");
                int choice = sc.nextInt();

                for(int i = 0; i < choice; i++) {

                    System.out.println("Enter Student name");
                    String name = sc.next();

                    System.out.println("Enter student id");
                    int id = sc.nextInt();

                    System.out.println("Enter student age");
                    int age = sc.nextInt();

                    students.add(new student(id, name, age));
                }

                for(student s : students) {

                    System.out.println("Name: " + s.name);
                    System.out.println("ID: " + s.id);
                    System.out.println("Age: " + s.age);
                }

                break;

            case 2:

                System.out.println("Enter the student id you want to update");
                int search = sc.nextInt();

                boolean found = false;

                for(student s : students) {

                    if(s.id == search) {

                        System.out.println("Enter new name");
                        s.name = sc.next();

                        System.out.println("Enter new age");
                        s.age = sc.nextInt();

                        System.out.println("Student detail updated successfully");

                        found = true;
                        break;
                    }
                }

                if(found == false) {
                    System.out.println("Student detail not found");
                }

                break;

            case 3:

                System.out.println("Exiting...");
                break;

            default:

                System.out.println("Invalid choice");
            }

        } while(choose != 3);

        sc.close();
    }
}
