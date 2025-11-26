import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GradeManager gm = new GradeManager();
        Scanner sc = new Scanner(System.in);
        System.out.println("Student Grade Tracker");
        System.out.println("Commands: add, remove, list, report, exit");

        while (true) {
            System.out.print("\n> ");
            String cmd = sc.next();
            if (cmd.equalsIgnoreCase("add")) {
                sc.nextLine(); // consume newline left by next()
                System.out.print("Student name: ");
                String name = sc.nextLine().trim();
                System.out.print("Score (0-100): ");
                String scoreText = sc.next();
                double score;
                try {
                    score = Double.parseDouble(scoreText);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Try again.");
                    continue;
                }
                gm.addRecord(name, score);
                System.out.println("Added.");
            } else if (cmd.equalsIgnoreCase("remove")) {
                System.out.print("Index to remove (starting 1): ");
                int idx;
                try {
                    idx = Integer.parseInt(sc.next());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid index.");
                    continue;
                }
                boolean ok = gm.removeRecord(idx - 1);
                System.out.println(ok ? "Removed." : "Index invalid.");
            } else if (cmd.equalsIgnoreCase("list") || cmd.equalsIgnoreCase("report")) {
                System.out.println(gm.report());
            } else if (cmd.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Unknown command. Use add, remove, list, report, exit.");
            }
        }
        sc.close();
    }
}
