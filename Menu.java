package HW3;

import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        User [] users = new User[200];
        int count = 0;
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("PRESS [1] ADD USER");
            System.out.println("PRESS [2] TO LIST USERS");
            System.out.println("PRESS [0] TO EXIT ");
            int userChoice = sc.nextInt();
            if (userChoice == 1) {
                System.out.println("PRESS [1] TO ADD STUDENT");
                System.out.println("PRESS [2] TO ADD STAFF");
                int subUserChoice = sc.nextInt();
                if (subUserChoice == 1) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.println("Enter login: ");
                    String login = sc.next();
                    System.out.println("ENTER PASSWORD: ");
                    String password = sc.next();
                    System.out.println("ENTER NAME: ");
                    String name = sc.next();
                    System.out.println("ENTER SURNAME: ");
                    String surname = sc.next();
                    System.out.println("ENTER GPA: ");
                    double gpa = sc.nextDouble();
                    users[count] = new Student(id, login, password, name, surname, gpa);
                    count++;
                } else if (subUserChoice == 2) {
                    System.out.println("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.println("Enter login: ");
                    String login = sc.next();
                    System.out.println("ENTER PASSWORD: ");
                    String password = sc.next();
                    System.out.println("ENTER NAME: ");
                    String name = sc.next();
                    System.out.println("ENTER SURNAME: ");
                    String surname = sc.next();
                    System.out.println("ENTER SALARY: ");
                    double salary = sc.nextDouble();
                    users[count] = new Staff(id, login, password, name, surname, salary);
                    count++;
                }
            } else if (userChoice == 2) {
                System.out.println("PRESS [1] TO LIST STUDENTS");
                System.out.println("PRESS [2] TO LIST STAFF");
                int listChoice = sc.nextInt();
                if (listChoice == 1) {
                    for(int i = 0; i < count; i ++ ){
                        if(users[i] instanceof Student){
                            System.out.println(users[i].toString());
                        }
                    }
                } else if (listChoice == 2) {
                    for(int i = 0; i < count; i ++ ){
                        if(users[i] instanceof Staff){
                            System.out.println(users[i].toString());
                        }
                    }
                }
            } else if(userChoice == 0){
                break;
            }
        }
    }
}
