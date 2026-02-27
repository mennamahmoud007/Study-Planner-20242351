import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Subject> subjects = new ArrayList<>();
        while (true) {
            System.out.println("\n=========== STUDY PLANNER ===========");
            System.out.println("Choose a number from the menu below: ");
            System.out.println("1. Add Subject");
            System.out.println("2. Add Study Session");
            System.out.println("3. Show All Subjects");
            System.out.println("4. Show Most Studied Subject");
            System.out.println("5. Exit");
            int choice = input.nextInt();
            input.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter subject name: ");
                    String name = input.nextLine();
                    subjects.add(new Subject(name));
                    System.out.println("Subject added successfully");
                    break;
                case 2:
                    System.out.print("Enter subject name: ");
                    String subjectName = input.nextLine();
                    Subject found = null;
                    for (Subject s : subjects) {
                        if (s.getName().equalsIgnoreCase(subjectName)) {
                            found = s;
                            break;
                        }
                    }
                    if (found == null) {
                        System.out.println("Subject not found, please add the subject first");
                    } else {
                        System.out.print("Enter duration in minutes: ");
                        int duration = input.nextInt();
                        input.nextLine();
                       found.addSession(duration);
                        System.out.println("Session added to " + found.getName());
                    }
                    break;
                case 3:
                    for (Subject s : subjects) {
                        System.out.println("Subject: " + s.getName()
                                + " | Total Minutes: " + s.getTotalStudyTime()
                                + " | Sessions: " + s.getNumberOfSessions());
                    }
                    break;
                case 4:
                     if (subjects.isEmpty()) {
                     System.out.println("No subjects available!");
                     break;
                    }
                    Subject top = subjects.get(0);
                     for (Subject s : subjects) {
                         if (s.getTotalStudyTime() > top.getTotalStudyTime()) {
                             top = s;
                        }
                    }
                    System.out.println("Most Studied Subject: " + top.getName()
                          + " | Total Minutes: " + top.getTotalStudyTime());
                     break;  
                case 5:
                    System.out.println("Good luck studying, goodbye");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid choice, please choose a valid option");
            }
        }
    }
}