
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static EventService eventService = new EventService();
    static StudentService studentService = new StudentService();
    static RegistrationService registrationService = new RegistrationService();
    static AdminService adminService = new AdminService();
    static StatisticsService statisticsService = new StatisticsService();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== COLLEGE EVENT MANAGEMENT =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Student Login");
            System.out.println("3. Student Registration");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    adminLogin();
                    break;

                case 2:
                    studentLogin();
                    break;

                case 3:
                    registerStudent();
                    break;

                case 4:
                    System.out.println("Thank you for using our application!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }

    // Admin Login
    public static void adminLogin() {

        System.out.println("\n===== ADMIN LOGIN =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (adminService.login(username, password)) {
            adminDashboard();
        }
    }

    // Admin Dashboard
    public static void adminDashboard() {

        int choice;

        do {

            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. Add Event");
            System.out.println("2. View Events");
            System.out.println("3. Update Event");
            System.out.println("4. Delete Event");
            System.out.println("5. View Students");
            System.out.println("6. View All Registrations");
            System.out.println("7. View Event Statistics");
            System.out.println("8. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Event Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Event Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Venue: ");
                    String venue = sc.nextLine();

                    System.out.print("Enter Maximum Participants: ");
                    int seats = sc.nextInt();
                    sc.nextLine();

                    Event event = new Event(
                        name, category, date, venue, seats
                    );

                    eventService.addEvent(event);
                    break;

                case 2:
                    eventService.viewEvents();
                    break;

                case 3:

                    System.out.print("Enter Event ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Event Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("Enter New Date (YYYY-MM-DD): ");
                    String newDate = sc.nextLine();

                    System.out.print("Enter New Venue: ");
                    String newVenue = sc.nextLine();

                    System.out.print("Enter New Maximum Participants: ");
                    int newSeats = sc.nextInt();
                    sc.nextLine();

                    eventService.updateEvent(
                        updateId, newName, newCategory,
                        newDate, newVenue, newSeats
                    );
                    break;

                case 4:

                    System.out.print("Enter Event ID to Delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    eventService.deleteEvent(deleteId);
                    break;

                case 5:
                    studentService.viewStudents();
                    break;

                case 6:
                    registrationService.viewAllRegistrations();
                    break;

                case 7:
                    statisticsService.viewStatistics();
                    break;

                case 8:
                    System.out.println("Admin Logged Out Successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }

    // Student Registration
    public static void registerStudent() {

        System.out.println("\n===== STUDENT REGISTRATION =====");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Student student = new Student(
            name, department, email, password
        );

        studentService.registerStudent(student);
    }

    // Student Login
    public static void studentLogin() {

        System.out.println("\n===== STUDENT LOGIN =====");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (studentService.loginStudent(email, password)) {

            int studentId = studentService.getStudentIdByEmail(email);

            if (studentId != -1) {
                studentDashboard(studentId);
            }
        }
    }

    // Student Dashboard
    public static void studentDashboard(int studentId) {

        int choice;

        do {

            System.out.println("\n===== STUDENT DASHBOARD =====");
            System.out.println("1. View Events");
            System.out.println("2. Register for Event");
            System.out.println("3. View My Registrations");
            System.out.println("4. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    eventService.viewEvents();
                    break;

                case 2:

                    eventService.viewEvents();

                    System.out.print("Enter Event ID to Register: ");
                    int eventId = sc.nextInt();
                    sc.nextLine();

                    registrationService.registerForEvent(
                        studentId, eventId
                    );
                    break;

                case 3:

                    registrationService.viewRegisteredEvents(studentId);
                    break;

                case 4:
                    System.out.println("Student Logged Out Successfully!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }
}
