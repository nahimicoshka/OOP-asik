public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("the number of lockers must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        // the number of the new locker is 1, 2, 3, ...
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    // finds the locker of a student by name, or returns null
    public Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }
        return null;
    }

    // rules 2 and 3
    public Locker put(Student student) {
        if (findLocker(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (locker.isFree() && locker.getSize() >= student.getBagSize()) {
                // strictly smaller, so on equal sizes the smaller number stays
                if (best == null || locker.getSize() < best.getSize()) {
                    best = locker;
                }
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = findLocker(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        locker.take();
        return locker;
    }

    public String status() {
        String text = "";
        for (int i = 0; i < count; i++) {
            text = text + lockers[i].shortText() + "\n";
        }
        return text;
    }

    public String report() {
        String text = "";
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bags = 0;
        int empty = 0;
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            text = text + locker.reportText() + "\n";
            if (locker.isFree()) {
                freeVolume = freeVolume + locker.getSize();
            } else {
                occupied++;
                occupiedVolume = occupiedVolume + locker.getSize();
                bags = bags + locker.getOwner().getBagSize();
                empty = empty + locker.getEmptySpace();
            }
        }
        text = text + "Occupied lockers: " + occupied + " of " + count + "\n";
        text = text + "Free volume: " + freeVolume + " l\n";
        text = text + "Occupied volume: " + occupiedVolume + " l (bags " + bags
                + " l, empty " + empty + " l)";
        return text;
    }
}
