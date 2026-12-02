public class JamPasir {
    public static void main(String[] args) {

        // Bagian atas jam pasir
        for (int i = 5; i >= 1; i--) {

            // Mengatur spasi
            for (int s = 5; s > i; s--) {
                System.out.print("  ");
            }

            // Menampilkan angka
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }

        // Bagian bawah jam pasir
        for (int i = 2; i <= 5; i++) {

            // Mengatur spasi
            for (int s = 5; s > i; s--) {
                System.out.print("  ");
            }

            // Menampilkan angka
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }

}
