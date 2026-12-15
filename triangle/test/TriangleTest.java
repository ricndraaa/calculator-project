public class TriangleTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        check("3-3-3 sama sisi", new Triangle(3, 3, 3).type().equals("Sama sisi"));
        check("5-5-8 sama kaki", new Triangle(5, 5, 8).type().equals("Sama kaki"));
        check("4-6-7 sembarang", new Triangle(4, 6, 7).type().equals("Sembarang"));
        check("3-4-5 siku-siku", new Triangle(3, 4, 5).isRight());
        check("0.3-0.4-0.5 siku-siku", new Triangle(0.3, 0.4, 0.5).isRight());
        check("4-6-7 bukan siku-siku", !new Triangle(4, 6, 7).isRight());
        check("keliling 3-4-5 = 12", close(new Triangle(3, 4, 5).perimeter(), 12));
        check("luas 3-4-5 = 6", close(new Triangle(3, 4, 5).area(), 6));
        check("sisi 1-2-3 ditolak", throwsError(() -> new Triangle(1, 2, 3)));
        check("sisi 0 ditolak", throwsError(() -> new Triangle(0, 4, 5)));
        check("sisi negatif ditolak", throwsError(() -> new Triangle(-3, 4, 5)));

        System.out.println("\nHasil: " + passed + " lulus, " + failed + " gagal");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "[LULUS] " : "[GAGAL] ") + name);
        if (ok) {
            passed++;
        } else {
            failed++;
        }
    }

    private static boolean close(double actual, double expected) {
        return Math.abs(actual - expected) < 1e-9;
    }

    private static boolean throwsError(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }
}
