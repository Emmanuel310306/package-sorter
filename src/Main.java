import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Sorter sorter = new Sorter(5, "CHENNAI", "BENGALURU", "HYDERABAD");
        Scanner scanner = new Scanner(System.in);
        int count = 0;

        System.out.println("Package Sorting Simulator");
        System.out.println("Destinations: Chennai, Bengaluru, Hyderabad");

        while (true) {
            System.out.print("Enter destination (or 'exit'): ");
            if (!scanner.hasNextLine()) break;
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;
            if (input.isEmpty()) continue;

            Parcel parcel = new Parcel("PKG-" + (++count), input);
            System.out.println(parcel.id() + " -> " + sorter.sort(parcel));
        }
        sorter.printReport();
    }
}
