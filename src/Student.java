public class Student {

    private final String usn;
    private final String name;
    private final String branch;

    // Unique ID, e.g. 1AB24IS001

    public Student(String usn, String name, String branch) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
    }

    public String getUsn() {
        return usn;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    @Override
    public String toString() {
        return usn + " | " + name + " | " + branch;
    }
}