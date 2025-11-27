import hostel.HostelManagement;
import java.util.Scanner;
public class MainApp 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        HostelManagement system = new HostelManagement();
        System.out.println("Welcome to Hostel Management System!");
        int choice = 0;
        while (choice != 11) 
        {
            System.out.println("\n--- HOSTEL DASHBOARD ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Room No");
            System.out.println("4. View Available Rooms");
            System.out.println("5. Remove Student");
            System.out.println("6. View Total Students");
            System.out.println("7. Show Hostel Rules");
            System.out.println("8. Apply for Mess Pass");
            System.out.println("9. Submit Complaint");
            System.out.println("10. Display Welcome Message (Thread)");
            System.out.println("11. Exit");
            System.out.print("Enter your choice : ");
            try 
            {
                choice = sc.nextInt();
                sc.nextLine(); 
            } 
            catch (Exception e) 
            {
                System.out.println("Invalid input. Please enter a number from 1 to 11.");
                sc.nextLine(); 
                continue;
            }
            if (choice == 1) 
            {
                system.addStudent();
            } 
            else if (choice == 2) 
            {
                system.viewAllStudents();
            } 
            else if (choice == 3) 
            {
                system.searchByRoom();
            } 
            else if (choice == 4) 
            {
                system.viewAvailableRooms();
            } 
            else if (choice == 5) 
            {
                system.removeStudent();
            } 
            else if (choice == 6) 
            {
                system.viewTotalStudents();
            } 
            else if (choice == 7) 
            {
                system.showHostelRules();
            } 
            else if (choice == 8) 
            {
                system.issueMessPass();
            } 
            else if (choice == 9) 
            {
                system.submitComplaint();
            } 
            else if (choice == 10) 
            {
                system.displayWelcomeMessage();
            }
            else if (choice == 11) 
            {
                System.out.println("Thank you for using GGP Hostel Management System.");
            } 
            else 
            {
                System.out.println("Invalid choice. Please select from the dashboard.");
            }
        }
    }
}
