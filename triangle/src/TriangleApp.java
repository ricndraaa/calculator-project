import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

public class TriangleApp {

    private static final String CONFIG_PATH = "config/app.properties";

    public static void main(String[] args) {
        int decimalPlaces = loadDecimalPlaces();
        String format = "%." + decimalPlaces + "f";
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=== Segitiga ===");
            Double a = readNumber(scanner, "Sisi a: ");
            Double b = (a == null) ? null : readNumber(scanner, "Sisi b: ");
            Double c = (b == null) ? null : readNumber(scanner, "Sisi c: ");
            if (c == null) {
                return;
            }

            try {
                Triangle t = new Triangle(a, b, c);
                System.out.println("Jenis      : " + t.type() + (t.isRight() ? " (siku-siku)" : ""));
                System.out.println("Keliling   : " + String.format(format, t.perimeter()));
                System.out.println("Luas       : " + String.format(format, t.area()));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("\nHitung lagi? (y/n): ");
            if (!scanner.hasNextLine() || !scanner.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.println("Sampai jumpa.");
                return;
            }
            System.out.println();
        }
    }

    // Mengembalikan null saat input habis (Ctrl+D / Ctrl+Z), jadi program keluar tanpa crash.
    private static Double readNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka, contoh: 5 atau 2.5");
            }
        }
    }

    private static int loadDecimalPlaces() {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(CONFIG_PATH)) {
            props.load(in);
        } catch (IOException e) {
            return 2;
        }
        try {
            return Math.max(0, Integer.parseInt(props.getProperty("decimal.places", "2").trim()));
        } catch (NumberFormatException e) {
            return 2;
        }
    }
}
