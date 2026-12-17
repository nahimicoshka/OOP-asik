public class Locker {
    private int number;
    private int size;
    private Student owner; // null means the locker is free

    public Locker(int number, int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (!isFree()) {
            throw new IllegalArgumentException("locker " + number + " is not free");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("the bag does not fit into locker " + number);
        }
        owner = student;
    }

    public void take() {
        owner = null;
    }

    // free space left in the locker (0 if the locker is free)
    public int getEmptySpace() {
        if (isFree()) {
            return 0;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    // short text for "status"
    public String shortText() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    // longer text for "report"
    public String reportText() {
        if (isFree()) {
            return shortText();
        }
        return shortText() + ", empty " + getEmptySpace() + " l";
    }
}

