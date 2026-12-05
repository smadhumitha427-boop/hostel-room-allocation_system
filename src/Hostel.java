import java.util.*;

public class Hostel {

    private final String name;

    private final Map<Integer, Room> rooms = new TreeMap<>();
    // Sorted by room number

    private final Map<String, Student> students = new LinkedHashMap<>();
    // Keeps registration order

    public Hostel(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // ------------------------- ROOMS -------------------------

    public void addRoom(int roomNumber, int capacity) throws HostelException {

        if (roomNumber <= 0) {
            throw new HostelException("Room number must be greater than 0.");
        }

        if (capacity < 1 || capacity > 6) {
            throw new HostelException("Number of beds must be between 1 and 6.");
        }

        if (rooms.containsKey(roomNumber)) {
            throw new HostelException("Room " + roomNumber + " already exists.");
        }

        rooms.put(roomNumber, new Room(roomNumber, capacity));
    }

    public Room getRoom(int roomNumber) throws HostelException {

        Room room = rooms.get(roomNumber);

        if (room == null) {
            throw new HostelException("Room " + roomNumber + " does not exist.");
        }

        return room;
    }

    public Collection<Room> getAllRooms() {
        return rooms.values();
    }

    public int getTotalBeds() {

        int total = 0;

        for (Room room : rooms.values()) {
            total += room.getCapacity();
        }

        return total;
    }

    public int getOccupiedBeds() {

        int total = 0;

        for (Room room : rooms.values()) {
            total += room.getOccupiedCount();
        }

        return total;
    }

    // ------------------------ STUDENTS ------------------------

    public void registerStudent(String usn, String studentName, String branch)
            throws HostelException {

        usn = usn.replace(";", "").trim().toUpperCase();
        studentName = studentName.replace(";", " ").trim();
        branch = branch.replace(";", " ").trim().toUpperCase();

        if (usn.isEmpty() || studentName.isEmpty() || branch.isEmpty()) {
            throw new HostelException("USN, name and branch cannot be empty.");
        }

        if (students.containsKey(usn)) {
            throw new HostelException("Student " + usn + " is already registered.");
        }

        students.put(usn, new Student(usn, studentName, branch));
    }

    public Student getStudent(String usn) throws HostelException {

        String key = usn.trim().toUpperCase();

        Student student = students.get(key);

        if (student == null) {
            throw new HostelException("No student registered with USN " + key + ".");
        }

        return student;
    }

    public Collection<Student> getAllStudents() {
        return students.values();
    }

    // ----------------------- ALLOCATION ----------------------

    // Returns the room a student lives in, or null if not allotted yet

    public Room findRoomOf(String usn) {

        String key = usn.trim().toUpperCase();

        for (Room room : rooms.values()) {

            if (room.hasStudent(key)) {
                return room;
            }
        }

        return null;
    }

    public void allocate(String usn, int roomNumber) throws HostelException {

        Student student = getStudent(usn);

        checkNotAlreadyAllotted(student);

        getRoom(roomNumber).addStudent(student);
    }

    // Puts the student in the first room (lowest number) that has a free bed

    public int autoAllocate(String usn) throws HostelException {

        Student student = getStudent(usn);

        checkNotAlreadyAllotted(student);

        for (Room room : rooms.values()) {

            if (!room.isFull()) {

                room.addStudent(student);

                return room.getRoomNumber();
            }
        }

        throw new HostelException("No vacant bed available in any room.");
    }

    public int vacate(String usn) throws HostelException {

        Student student = getStudent(usn);

        Room room = findRoomOf(student.getUsn());

        if (room == null) {
            throw new HostelException(student.getName() + " is not allotted to any room.");
        }

        room.removeStudent(student.getUsn());

        return room.getRoomNumber();
    }

    private void checkNotAlreadyAllotted(Student student) throws HostelException {

        Room current = findRoomOf(student.getUsn());

        if (current != null) {
            throw new HostelException(
                student.getName() + " is already in Room "
                + current.getRoomNumber() + ". Vacate first."
            );
        }
    }
}