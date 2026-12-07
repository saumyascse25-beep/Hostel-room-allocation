public class Room {
    public enum Status {
        AVAILABLE, BLOCKED, BOOKED
    }

    private final int roomNumber;
    private Status status;
    private String studentName;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.status = Status.AVAILABLE;
        this.studentName = "";
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public Status getStatus() {
        return status;
    }

    public String getStudentName() {
        return studentName;
    }

    public boolean book(String name) {
        if (status != Status.AVAILABLE || name == null || name.trim().isEmpty()) {
            return false;
        }
        studentName = name.trim();
        status = Status.BOOKED;
        return true;
    }

    public boolean block() {
        if (status != Status.AVAILABLE) {
            return false;
        }
        status = Status.BLOCKED;
        return true;
    }

    public boolean unblock() {
        if (status != Status.BLOCKED) {
            return false;
        }
        status = Status.AVAILABLE;
        return true;
    }

    public boolean release() {
        if (status != Status.BOOKED) {
            return false;
        }
        studentName = "";
        status = Status.AVAILABLE;
        return true;
    }
}

