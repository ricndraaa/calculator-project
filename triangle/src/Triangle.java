public class Triangle {

    private static final double EPSILON = 1e-9;

    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Semua sisi harus lebih besar dari 0.");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException(
                    "Bukan segitiga: jumlah dua sisi harus lebih besar dari sisi ketiga.");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public String type() {
        if (same(a, b) && same(b, c)) {
            return "Sama sisi";
        }
        if (same(a, b) || same(b, c) || same(a, c)) {
            return "Sama kaki";
        }
        return "Sembarang";
    }

    public boolean isRight() {
        double[] s = {a, b, c};
        java.util.Arrays.sort(s);
        // Toleransi relatif, supaya sisi pecahan seperti 0.3, 0.4, 0.5 tetap terbaca siku-siku.
        return Math.abs(s[0] * s[0] + s[1] * s[1] - s[2] * s[2]) <= 1e-9 * s[2] * s[2];
    }

    public double perimeter() {
        return a + b + c;
    }

    // Rumus Heron: luas dihitung dari tiga sisi, tanpa perlu tinggi.
    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    private static boolean same(double x, double y) {
        return Math.abs(x - y) < EPSILON;
    }
}
