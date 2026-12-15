public class CalculatorTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        check("tambah 7 + 5 = 12", Calculator.add(7, 5), 12);
        check("kurang 7 - 10 = -3", Calculator.subtract(7, 10), -3);
        check("kali 2.5 * 4 = 10", Calculator.multiply(2.5, 4), 10);
        check("bagi 9 / 2 = 4.5", Calculator.divide(9, 2), 4.5);
        check("sisa bagi 17 % 5 = 2", Calculator.modulo(17, 5), 2);
        check("pangkat 2 ^ 10 = 1024", Calculator.power(2, 10), 1024);
        checkThrows("bagi dengan nol ditolak", () -> Calculator.divide(5, 0));
        checkThrows("sisa bagi dengan nol ditolak", () -> Calculator.modulo(5, 0));

        System.out.println("\nHasil: " + passed + " lulus, " + failed + " gagal");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String name, double actual, double expected) {
        if (Math.abs(actual - expected) < 1e-9) {
            System.out.println("[LULUS] " + name);
            passed++;
        } else {
            System.out.println("[GAGAL] " + name + " (didapat " + actual + ")");
            failed++;
        }
    }

    private static void checkThrows(String name, Runnable action) {
        try {
            action.run();
            System.out.println("[GAGAL] " + name + " (tidak ada error)");
            failed++;
        } catch (ArithmeticException e) {
            System.out.println("[LULUS] " + name);
            passed++;
        }
    }
}
