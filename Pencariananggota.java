import java.util.Scanner;

public class Pencariananggota {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] anggota = {
            "Andi", "Budi", "Citra", "Dina", "Eko"
        };

        System.out.print("Masukkan nama anggota: ");
        String nama = input.nextLine();

        boolean ditemukan = false;

        for (int i = 0; i < anggota.length; i++) {
            if (anggota[i].equals(nama)) {
                ditemukan = true;
                break;
            }
        }

        if (ditemukan) {
            System.out.println("Nama " + nama + " terdaftar.");
        } else {
            System.out.println("Nama " + nama + " tidak terdaftar.");
        }

        input.close();
    }
}