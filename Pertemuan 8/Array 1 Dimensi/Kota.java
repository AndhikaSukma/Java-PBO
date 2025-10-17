import java.util.ArrayList;
import java.util.Scanner;

public class Kota {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> daftarKota = new ArrayList<>();

        System.out.println("==================================");
        System.out.println("     PROGRAM DAFTAR NAMA KOTA     ");
        System.out.println("==================================\n");

        System.out.print("Masukkan jumlah data kota: ");
        int jumlah = input.nextInt();
        input.nextLine(); // membersihkan buffer

        for (int i = 0; i < jumlah; i++) {
            System.out.printf("Masukkan nama kota ke-%d: ", (i + 1));
            String namaKota = input.nextLine().trim();

            // Validasi input kosong
            if (namaKota.isEmpty()) {
                System.out.println("⚠️  Nama kota tidak boleh kosong, coba lagi!");
                i--; // ulangi input
            } else {
                daftarKota.add(namaKota);
            }
        }

        System.out.println("\n==================================");
        System.out.println("        DAFTAR NAMA KOTA          ");
        System.out.println("==================================");

        int no = 1;
        for (String kota : daftarKota) {
            System.out.printf("%2d. %s%n", no++, kota);
        }

        System.out.println("\nTotal kota yang dimasukkan: " + daftarKota.size());
        System.out.println("==================================");
        System.out.println("Terima kasih telah menggunakan program ini!");
        System.out.println("==================================");

        input.close();
    }
}

