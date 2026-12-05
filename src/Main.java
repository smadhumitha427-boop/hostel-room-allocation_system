import java.io.IOException;
import java.util.Scanner;

public class Main {

    private static final String DATA_FILE = "hostel_data.txt";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Hostel hostel = loadHostel();

        System.out.println("=============================================");
        System.out.println("  " + hostel.getName() + " - Room Allocation System");
        System.out.println("=============================================");

        boolean running = true;

        while (running) {

            printMenu();

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        addRoom(hostel);
                        break;

                    case 2:
                        registerStudent(hostel);
                        break;

                    case 3:
                        allocateRoom(hostel);
                        break;

                    case 4:
                        autoAllocate(hostel);
                        break;

                    case 5:
                        vacateRoom(hostel);
                        break;

                    case 6:
                        viewRooms(hostel);
                        break;

                    case 7:
                        viewVacantRooms(hostel);
                        break;

                    case 8:
                        searchStudent(hostel);
                        break;

                    case 9:
                        viewStudents(hostel);
                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice. Please pick a number from 0 to 9.");
                }

            } catch (HostelException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }

        saveData(hostel);

        System.out.println("Data saved. Goodbye!");
    }

    // ---------------------- MENU ----------------------

    private static void printMenu() {

        System.out.println();
        System.out.println("1. Add a room");
        System.out.println("2. Register a student");
        System.out.println("3. Allot a specific room to a student");
        System.out.println("4. Auto-allot the first vacant bed");
        System.out.println("5. Vacate a student from their room");
        System.out.println("6. View all rooms");
        System.out.println("7. View vacant rooms");
        System.out.println("8. Search a student");
        System.out.println("9. View all students");
        System.out.println("0. Save and exit");
    }

    // ---------------------- ACTIONS ----------------------

    private static void addRoom(Hostel hostel) throws HostelException {

        int number = readInt("Room number: ");
        int capacity = readInt("Number of beds (1-6): ");

        hostel.addRoom(number, capacity);

        System.out.println("[OK] Room " + number + " added with " + capacity + " bed(s).");

        saveData(hostel);
    }

    private static void registerStudent(Hostel hostel) throws HostelException {

        String usn = readText("USN: ");
        String name = readText("Name: ");
        String branch = readText("Branch (e.g. ISE): ");

        hostel.registerStudent(usn, name, branch);

        System.out.println("[OK] Student registered.");

        saveData(hostel);
    }

    private static void allocateRoom(Hostel hostel) throws HostelException {

        String usn = readText("Student USN: ");
        int roomNumber = readInt("Room number: ");

        hostel.allocate(usn, roomNumber);

        System.out.println("[OK] Room " + roomNumber + " allotted.");

        saveData(hostel);
    }

    private static void autoAllocate(Hostel hostel) throws HostelException {

        String usn = readText("Student USN: ");

        int roomNumber = hostel.autoAllocate(usn);

        System.out.println("[OK] Allotted Room " + roomNumber + ".");

        saveData(hostel);
    }

    private static void vacateRoom(Hostel hostel) throws HostelException {

        String usn = readText("Student USN: ");

        int roomNumber = hostel.vacate(usn);

        System.out.println("[OK] Vacated from Room " + roomNumber + ".");

        saveData(hostel);
    }

    private static void viewRooms(Hostel hostel) {

        if (hostel.getAllRooms().isEmpty()) {
            System.out.println("No rooms added yet.");
            return;
        }

        System.out.println();

        System.out.printf("%-8s %-8s %-10s %-8s%n",
                "Room", "Beds", "Occupied", "Vacant");

        System.out.println("-------------------------------------");

        for (Room room : hostel.getAllRooms()) {

            System.out.printf("%-8d %-8d %-10d %-8d%n",
                    room.getRoomNumber(),
                    room.getCapacity(),
                    room.getOccupiedCount(),
                    room.getVacancies());

            for (Student s : room.getOccupants()) {
                System.out.println("      -> " + s);
            }
        }

        System.out.println("-------------------------------------");

        System.out.println("Total: " + hostel.getOccupiedBeds() + " of "
                + hostel.getTotalBeds() + " beds occupied.");
    }

    private static void viewVacantRooms(Hostel hostel) {

        boolean found = false;

        for (Room room : hostel.getAllRooms()) {

            if (!room.isFull()) {

                System.out.println("Room " + room.getRoomNumber() + " -> "
                        + room.getVacancies() + " vacant bed(s)");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No vacant beds (the hostel is full, or no rooms are added yet).");
        }
    }

    private static void searchStudent(Hostel hostel) throws HostelException {

        String usn = readText("Student USN: ");

        Student student = hostel.getStudent(usn);

        Room room = hostel.findRoomOf(student.getUsn());

        System.out.println(student);

        if (room == null) {
            System.out.println("Status: not allotted to any room yet.");
        } else {
            System.out.println("Status: staying in Room " + room.getRoomNumber());
        }
    }

    private static void viewStudents(Hostel hostel) {

        if (hostel.getAllStudents().isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        for (Student s : hostel.getAllStudents()) {

            Room room = hostel.findRoomOf(s.getUsn());

            String where = (room == null)
                    ? "Not allotted"
                    : "Room " + room.getRoomNumber();

            System.out.println(s + "  ->  " + where);
        }
    }

    // ---------------------- SAVE / LOAD ----------------------

    private static Hostel loadHostel() {

        try {

            return FileStore.load(DATA_FILE, "Campus Hostel");

        } catch (Exception e) {

            System.out.println("[WARNING] Could not read " + DATA_FILE
                    + " (" + e.getMessage() + "). Starting fresh.");

            return new Hostel("Campus Hostel");
        }
    }

    private static void saveData(Hostel hostel) {

        try {

            FileStore.save(hostel, DATA_FILE);

        } catch (IOException e) {

            System.out.println("[WARNING] Could not save data: " + e.getMessage());
        }
    }

    // ---------------------- INPUT HELPERS ----------------------

    private static String readText(String prompt) {

        System.out.print(prompt);

        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {

        while (true) {

            String text = readText(prompt);

            try {

                return Integer.parseInt(text);

            } catch (NumberFormatException e) {

                System.out.println("Please type a whole number.");
            }
        }
    }
}