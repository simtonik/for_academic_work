import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringHashTable table = new StringHashTable();

        int q = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < q && scanner.hasNextLine(); i++) {
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("ERROR");
                continue;
            }

            String[] parts = line.split("\\s+");
            String command = parts[0];

            switch (command) {
                case "PUT":
                    if (parts.length != 3) {
                        System.out.println("ERROR");
                    } else {
                        table.put(parts[1], parts[2]);
                        System.out.println("OK");
                    }
                    break;

                case "GET":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        String value = table.get(parts[1]);
                        System.out.println(value == null ? "NOT FOUND" : value);
                    }
                    break;

                case "REMOVE":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        System.out.println(
                                table.remove(parts[1]) ? "OK" : "NOT FOUND"
                        );
                    }
                    break;

                case "HAS":
                    if (parts.length != 2) {
                        System.out.println("ERROR");
                    } else {
                        System.out.println(
                                table.containsKey(parts[1]) ? "YES" : "NO"
                        );
                    }
                    break;

                case "SIZE":
                    if (parts.length != 1) {
                        System.out.println("ERROR");
                    } else {
                        System.out.println(table.size());
                    }
                    break;

                default:
                    System.out.println("ERROR");
            }
        }
    }
}
