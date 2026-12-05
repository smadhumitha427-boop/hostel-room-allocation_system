import java.io.*;

// Saves the hostel to a text file and loads it back, so data is not lost
// when the program closes.
//
// File format (one record per line):
// ROOM;101;3
// STUDENT;1AB24IS001;Asha R;ISE
// ALLOT;1AB24IS001;101

public class FileStore {

    public static void save(Hostel hostel, String fileName) throws IOException {

        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {

            for (Room room : hostel.getAllRooms()) {
                out.println("ROOM;" + room.getRoomNumber() + ";" + room.getCapacity());
            }

            for (Student s : hostel.getAllStudents()) {
                out.println("STUDENT;" + s.getUsn() + ";" + s.getName() + ";" + s.getBranch());
            }

            for (Room room : hostel.getAllRooms()) {

                for (Student s : room.getOccupants()) {
                    out.println("ALLOT;" + s.getUsn() + ";" + room.getRoomNumber());
                }
            }
        }
    }

    public static Hostel load(String fileName, String hostelName)
            throws IOException, HostelException {

        Hostel hostel = new Hostel(hostelName);

        File file = new File(fileName);

        if (!file.exists()) {
            return hostel;   // First run: nothing saved yet
        }

        try (BufferedReader in = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = in.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] p = line.split(";");

                switch (p[0]) {

                    case "ROOM":
                        hostel.addRoom(
                            Integer.parseInt(p[1]),
                            Integer.parseInt(p[2])
                        );
                        break;

                    case "STUDENT":
                        hostel.registerStudent(p[1], p[2], p[3]);
                        break;

                    case "ALLOT":
                        hostel.allocate(
                            p[1],
                            Integer.parseInt(p[2])
                        );
                        break;

                    default:
                        break;
                }
            }
        }

        return hostel;
    }
}