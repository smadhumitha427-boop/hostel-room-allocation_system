import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Room {

    private final int roomNumber;
    private final int capacity;             // Number of beds

    private final List<Student> occupants = new ArrayList<>();
    // Students living here

    public Room(int roomNumber, int capacity) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupiedCount() {
        return occupants.size();
    }

    public int getVacancies() {
        return capacity - occupants.size();
    }

    public boolean isFull() {
        return occupants.size() >= capacity;
    }

    // Read-only view, so other classes cannot change our list directly
    public List<Student> getOccupants() {
        return Collections.unmodifiableList(occupants);
    }

    public boolean hasStudent(String usn) {
        for (Student s : occupants) {
            if (s.getUsn().equals(usn)) {
                return true;
            }
        }
        return false;
    }

    public void addStudent(Student student) throws HostelException {
        if (isFull()) {
            throw new HostelException(
                "Room " + roomNumber + " is full (" +
                capacity + "/" + capacity + " beds taken)."
            );
        }

        occupants.add(student);
    }

    public boolean removeStudent(String usn) {
        for (int i = 0; i < occupants.size(); i++) {
            if (occupants.get(i).getUsn().equals(usn)) {
                occupants.remove(i);
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " [" +
               occupants.size() + "/" + capacity + "]";
    }
}