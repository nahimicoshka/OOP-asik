import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // lockers
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: the number of lockers must be a number");
            return;
        }
        if (n < 1) {
            System.out.println("Error: the number of lockers must be positive");
            return;
        }
        LockerRoom room = new LockerRoom(n);

        String[] sizes = scanner.nextLine().trim().split("\\s+");
        for (int i = 0; i < sizes.length; i++) {
            try {
                room.addLocker(Integer.parseInt(sizes[i]));
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be a number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.print(room.status());

        // comands
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split("\\s+");
            String command = words[0];

            try {
                if (command.equals("put")) {
                    if (words.length != 3) {
                        System.out.println("Error: use: put NAME SIZE");
                        continue;
                    }
                    int size = Integer.parseInt(words[2]);
                    Student student = new Student(words[1], size);
                    Locker locker = room.put(student);
                    System.out.println(student.getName() + " -> locker " + locker.getNumber()
                            + " (" + locker.getSize() + " l)");
                } else if (command.equals("take")) {
                    if (words.length != 2) {
                        System.out.println("Error: use: take NAME");
                        continue;
                    }
                    Locker locker = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + locker.getNumber());
                } else if (command.equals("where")) {
                    if (words.length != 2) {
                        System.out.println("Error: use: where NAME");
                        continue;
                    }
                    Locker locker = room.findLocker(words[1]);
                    if (locker == null) {
                        System.out.println("Error: " + words[1] + " has no locker");
                    } else {
                        System.out.println(words[1] + ": locker " + locker.getNumber());
                    }
                } else if (command.equals("status")) {
                    System.out.print(room.status());
                } else if (command.equals("report")) {
                    System.out.println(room.report());
                } else {
                    System.out.println("Error: unknown command " + command);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: a bag size must be a number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}