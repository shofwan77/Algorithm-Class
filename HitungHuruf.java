
    import java.util.Scanner;

public class HitungHuruf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kalimat: ");
        String kalimat = input.nextLine();

        int jumlahKarakter = kalimat.length();
        int jumlahA = 0;

        for (int i = 0; i < kalimat.length(); i++) {
            if (kalimat.charAt(i) == 'a') {
                jumlahA++;
            }
        }

        String kapital = kalimat.toUpperCase();

        System.out.println("Jumlah seluruh karakter: " + jumlahKarakter);
        System.out.println("Jumlah huruf a: " + jumlahA);
        System.out.println("Kalimat huruf kapital: " + kapital);

        if (kalimat.length() > 0) {
            System.out.println("Karakter pertama: " + kalimat.charAt(0));
            System.out.println("Karakter terakhir: "
                    + kalimat.charAt(kalimat.length() - 1));
        } else {
            System.out.println("Kalimat kosong.");
        }

        input.close();
    }
}

