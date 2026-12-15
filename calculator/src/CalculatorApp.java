import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

public class CalculatorApp {

    private static final String CONFIG_PATH = "config/app.properties";

    public static void main(String[] args) {
        int decimalPlaces = loadDecimalPlaces();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String choice = readLine(scanner, "Pilih menu: ");
            if (choice == null || choice.equals("0")) {
                System.out.println("Sampai jumpa.");
                return;
            }
            if (!choice.matches("[1-6]")) {
                System.out.println("Menu tidak dikenal, pilih angka 0 sampai 6.\n");
                continue;
            }

            Double a = readNumber(scanner, "Angka pertama: ");
            Double b = (a == null) ? null : readNumber(scanner, "Angka kedua: ");
            if (b == null) {
                return;
            }

            try {
                double result = calculate(choice, a, b);
                System.out.printf("Hasil: %." + decimalPlaces + "f%n%n", result);
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }
    }

    static double calculate(String choice, double a, double b) {
        return switch (choice) {
            case "1" -> Calculator.add(a, b);
            case "2" -> Calculator.subtract(a, b);
            case "3" -> Calculator.multiply(a, b);
            case "4" -> Calculator.divide(a, b);
            case "5" -> Calculator.modulo(a, b);
            case "6" -> Calculator.power(a, b);
            default -> throw new IllegalArgumentException("Menu tidak dikenal: " + choice);
        };
    }

    private static void printMenu() {
        System.out.println("=== Kalkulator ===");
        System.out.println("1. Tambah (+)");
        System.out.println("2. Kurang (-)");
        System.out.println("3. Kali (*)");
        System.out.println("4. Bagi (/)");
        System.out.println("5. Sisa bagi (%)");
        System.out.println("6. Pangkat (^)");
        System.out.println("0. Keluar");
    }

    // Mengembalikan null saat input habis (Ctrl+D / Ctrl+Z), jadi program keluar tanpa crash.
    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
    }

    private static Double readNumber(Scanner scanner, String prompt) {
        while (true) {
            String input = readLine(scanner, prompt);
            if (input == null) {
                return null;
            }
            try {
                return Double.parseDouble(input.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka, contoh: 12 atau 3.5");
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
