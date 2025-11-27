package hostel;
import java.util.*;
class WelcomeThread extends Thread 
{
    public void run() 
    {
        System.out.println("We ensure comfortable accommodation for all students.");
    }
}
public class HostelManagement 
{
    int totalRooms = 5;
    int maxStudentsPerRoom = 3;
    HashMap<Integer, List<String>> roomData = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    public HostelManagement() 
    {
        for (int i = 1; i <= totalRooms; i++) 
        {
            roomData.put(i, new ArrayList<String>());
        }
    }
    public void addStudent() 
    {
        viewAvailableRooms();
        System.out.print("Enter room number to assign (1 to " + totalRooms + "): ");
        try 
        {
            int room = sc.nextInt();
            sc.nextLine();
	    if (room >= 1 && room <= totalRooms) 
            {
                List<String> students = roomData.get(room);
                if (students.size() < maxStudentsPerRoom) 
                {
                    System.out.print("Enter student name : ");
                    String name = sc.nextLine();
                    students.add(name);
                    System.out.println(name + " added to room " + room);
                } 
                else 
                {
                    System.out.println("Room " + room + " is already full.");
                }
            } 
            else 
            {
                System.out.println("Invalid room number.");
            }
        } 
        catch (Exception e) 
        {
            System.out.println("Invalid input. Please enter a numeric room number.");
            sc.nextLine();
        }
    }
    public void viewAllStudents() 
    {
        for (int room : roomData.keySet()) 
        {
            List<String> students = roomData.get(room);
            System.out.println("Room " + room + ": " + students);
        }
    }
    public void searchByRoom() 
    {
        System.out.print("Enter room number to search : ");
        try 
        {
            int room = sc.nextInt();
            sc.nextLine();
            if (room >= 1 && room <= totalRooms) 
            {
                List<String> students = roomData.get(room);
                if (students.size() > 0) 
                {
                    System.out.println("Students in room " + room + ": " + students);
                } 
                else 
                {
                    System.out.println("No students in room " + room);
                }
            } 
            else 
            {
                System.out.println("Invalid room number.");
            }
        } 
        catch (Exception e) 
        {
            System.out.println("Invalid input. Please enter a numeric room number.");
            sc.nextLine();
        }
    }
    public void viewAvailableRooms() 
    {
        int available = 0;
        for (int room : roomData.keySet()) 
        {
            int remaining = maxStudentsPerRoom - roomData.get(room).size();
            if (remaining > 0) 
            {
                System.out.println("Room " + room + " has " + remaining + " spot(s) available.");
                available++;
            }
        }
        if (available == 0) 
        {
            System.out.println("No available rooms. All rooms are full.");
        }
    }
    public void removeStudent() 
    {
        System.out.print("Enter room number : ");
        try 
        {
            int room = sc.nextInt();
            sc.nextLine();
            if (room >= 1 && room <= totalRooms) 
            {
                List<String> students = roomData.get(room);
                if (students.size() > 0) 
                {
                    System.out.print("Enter student name to remove : ");
                    String name = sc.nextLine();
                    if (students.contains(name)) 
                    {
                        students.remove(name);
                        System.out.println(name + " removed from room " + room);
                    } 
                    else 
                    {
                        System.out.println("Student not found in this room.");
                    }
                } 
                else 
                {
                    System.out.println("No students in room to remove.");
                }
            } 
            else 
            {
                System.out.println("Invalid room number.");
            }
        } 
        catch (Exception e) 
        {
            System.out.println("Invalid input. Please enter a numeric room number.");
            sc.nextLine();
        }
    }
    public void viewTotalStudents() 
    {
        int count = 0;
        for (List<String> students : roomData.values()) 
        {
            count = count + students.size();
        }
        System.out.println("Total students in hostel : " + count);
    }
    public void showHostelRules() 
    {
        System.out.println("Hostel Rules :");
        System.out.println("- Maintain cleanliness.");
        System.out.println("- Follow timing rules.");
        System.out.println("- No loud music or parties.");
    }
    public void issueMessPass() 
    {
        System.out.print("Enter student name to apply for Mess Pass : ");
        String name = sc.nextLine();
        boolean found = false;
        for (List<String> students : roomData.values()) 
        {
            if (students.contains(name)) 
            {
                found = true;
            }
        }
        if (found) 
        {
            System.out.println("Mess pass issued for " + name);
        } 
        else 
        {
            System.out.println("Student not found in hostel. Mess pass not allowed.");
        }
    }
    public void submitComplaint() 
    {
        System.out.print("Enter complaint : ");
        String complaint = sc.nextLine();
        System.out.println("Thank you. Your complaint has been recorded : " + complaint);
    }
    public void displayWelcomeMessage() 
    {
        WelcomeThread t = new WelcomeThread();
        t.start();
        try 
        {
            t.join();
        } 
        catch (InterruptedException e) 
        {
            System.out.println("Thread interrupted.");
        }
    }
}
