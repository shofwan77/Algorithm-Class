
    public class Kelipatan {
    static int hitungKelipatan(int angka) {
        int jumlah = 0;

        for (int i = 1; i <= angka; i++) {
            if (i % 3 == 0) {
                jumlah++;
            }
        }

        return jumlah;
    }

    public static void main(String[] args) {
        System.out.println(hitungKelipatan(21));
    }
}

