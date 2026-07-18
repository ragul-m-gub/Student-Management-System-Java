import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Name: ");
        String Name = sc.nextLine();

        System.out.println("Enter RollNo.: ");
        String RollNo = sc.nextLine();

        System.out.println("Enter Age: ");
        int Age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Gender (M/F): ");
        String Gender = sc.nextLine();

        System.out.println("Enter Department: ");
        String Department = sc.nextLine();

        System.out.println("Enter Mark in Subject 1: ");
        int m1 = sc.nextInt();

        System.out.println("Enter Mark in Subject 2: ");
        int m2 = sc.nextInt();

        System.out.println("Enter Mark in Subject 3: ");
        int m3 = sc.nextInt();

        System.out.println("Enter Mark in Subject 4: ");
        int m4 = sc.nextInt();

        System.out.println("Enter Mark in Subject 5: ");
        int m5 = sc.nextInt();

        int Marks = (m1 + m2 + m3 + m4 + m5);
        double Average = Marks / 5.0;

        System.out.println("Total Marks: " + Marks);
        System.out.println("Average: " + Average);

        char Grade;

        if (Average >= 90) {
            Grade = 'O';
        }
        else if (Average >= 75 && Average < 90) {
            Grade = 'A';
        }
        else if (Average >= 50 && Average < 75) {
            Grade = 'B';
        }
        else if (Average >= 35 && Average < 50) {
            Grade = 'C';
        }
        else {
            Grade = 'U';
        }

        System.out.println("\n==== Menu ====");
        System.out.println("1. Student Details");
        System.out.println("2. Student Marks");
        System.out.println("3. Student Grade");
        System.out.println("4. Exit");
        System.out.println("Enter your choice");

        int Detail = sc.nextInt();

        switch (Detail) {

            case 1:
                System.out.println("Name: " + Name);
                System.out.println("RollNo.: " + RollNo);
                System.out.println("Age: " + Age);
                System.out.println("Gender (M/F): " + Gender);
                System.out.println("Department: " + Department);
                break;

            case 2:
                System.out.println("Total Marks: " + Marks);
                System.out.println("Average: " + Average);
                break;

            case 3:
                System.out.println("Grade: " + Grade);
                break;

            case 4:
                System.out.println("Thank you!");
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}