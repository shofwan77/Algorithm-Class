public class PenggunaanListrik {

    // Method 1: Menampilkan seluruh data
    static void tampilkanData(int[][] listrik) {
        System.out.println("DATA PENGGUNAAN LISTRIK");

        for (int i = 0; i < listrik.length; i++) {
            System.out.print("Ruangan " + (i + 1) + ": ");

            for (int j = 0; j < listrik[i].length; j++) {
                System.out.print(listrik[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Method 2: Menghitung total penggunaan setiap ruangan
    static int hitungTotal(int[] ruangan) {
        int total = 0;

        for (int i = 0; i < ruangan.length; i++) {
            total += ruangan[i];
        }

        return total;
    }

    // Method 3: Mencari penggunaan tertinggi
    static int cariTertinggi(int[][] listrik) {
        int tertinggi = listrik[0][0];

        for (int i = 0; i < listrik.length; i++) {
            for (int j = 0; j < listrik[i].length; j++) {

                if (listrik[i][j] > tertinggi) {
                    tertinggi = listrik[i][j];
                }

            }
        }

        return tertinggi;
    }

    // Method 4: Mencari penggunaan terendah
    static int cariTerendah(int[][] listrik) {
        int terendah = listrik[0][0];

        for (int i = 0; i < listrik.length; i++) {
            for (int j = 0; j < listrik[i].length; j++) {

                if (listrik[i][j] < terendah) {
                    terendah = listrik[i][j];
                }

            }
        }

        return terendah;
    }

    public static void main(String[] args) {

        int[][] listrik = {
                { 120, 130, 115, 140 },
                { 100, 110, 105, 125 },
                { 150, 145, 160, 155 }
        };

        // 1. Menampilkan data
        tampilkanData(listrik);

        System.out.println("\nREKAP PENGGUNAAN LISTRIK");

        int totalSemua = 0;
        int totalTerbesar = 0;
        int ruanganTerbesar = 0;

        // 2. Menghitung total dan rata-rata setiap ruangan
        for (int i = 0; i < listrik.length; i++) {

            int total = hitungTotal(listrik[i]);
            double rataRata = (double) total / listrik[i].length;

            System.out.println("Ruangan " + (i + 1));
            System.out.println("Total: " + total);
            System.out.println("Rata-rata: " + rataRata);

            totalSemua += total;

            // 3. Menentukan ruangan dengan penggunaan terbesar
            if (total > totalTerbesar) {
                totalTerbesar = total;
                ruanganTerbesar = i + 1;
            }
        }

        // 4. Mencari penggunaan tertinggi dan terendah
        int tertinggi = cariTertinggi(listrik);
        int terendah = cariTerendah(listrik);

        System.out.println("\nHASIL AKHIR");
        System.out.println("Total seluruh penggunaan: " + totalSemua);
        System.out.println("Penggunaan tertinggi: " + tertinggi);
        System.out.println("Penggunaan terendah: " + terendah);

        System.out.println("Ruangan paling boros: Ruangan "
                + ruanganTerbesar);

        System.out.println("Total penggunaan terbesar: "
                + totalTerbesar);
    }

}
