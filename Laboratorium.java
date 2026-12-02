public class Laboratorium {

    public static void main(String[] args) {

        int[][] penggunaan = {
                { 2, 3, 1 },
                { 4, 2, 3 },
                { 1, 5, 2 }
        };

        int totalSemua = 0;
        int labTerbanyak = 0;
        int penggunaanTerbanyak = 0;

        // 1. Menampilkan seluruh data
        System.out.println("DATA PENGGUNAAN LABORATORIUM");

        for (int i = 0; i < penggunaan.length; i++) {
            System.out.print("Laboratorium " + (i + 1) + ": ");

            int totalLab = 0;

            for (int j = 0; j < penggunaan[i].length; j++) {
                System.out.print(penggunaan[i][j] + " ");
                totalLab += penggunaan[i][j];
            }

            // 2. Total penggunaan setiap laboratorium
            System.out.println("| Total: " + totalLab);

            // 3. Total seluruh laboratorium
            totalSemua += totalLab;

            // 4. Menentukan laboratorium terbanyak
            if (totalLab > penggunaanTerbanyak) {
                penggunaanTerbanyak = totalLab;
                labTerbanyak = i + 1;
            }
        }

        System.out.println("\nTotal seluruh penggunaan: " + totalSemua);

        System.out.println("Laboratorium paling banyak digunakan: Lab "
                + labTerbanyak);

        System.out.println("Jumlah penggunaan terbanyak: "
                + penggunaanTerbanyak);
    }

}
