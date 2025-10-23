import java.util.Scanner;

public class komisiPenjualan18 {
    public static void main(String[] args) {
        // Deklarasi variabel
        double omzet, komisi = 0, totalKomisi, bonusSertifikasi = 0;
        int rating;
        String sertifikasi;

        // Scanner untuk input
        Scanner sc = new Scanner(System.in);

        // Input omzet, rating, dan sertifikasi
        System.out.print("Masukkan omzet (Rp): ");
        omzet = sc.nextDouble();

        System.out.print("Masukkan rating (1-100): ");
        rating = sc.nextInt();

        System.out.print("Apakah memiliki sertifikasi? (ya/tidak): ");
        sertifikasi = sc.next();

        if (rating < 1 || rating > 100) {
        }
        if (omzet < 0) {
        }

        // Menentukan komisi berdasarkan omzet
        if (rating >= 70) {
            if (omzet < 50000000) {
                komisi = omzet * 0.01;
            } else if (omzet >= 50000000 && omzet < 100000000) {
                komisi = omzet * 0.02;
            } else if (omzet >= 100000000) {
                komisi = omzet * 0.03;
            }
        }

        if (rating >= 90) {
            komisi += komisi * 0.01;
        }

        if (rating >= 70 && sertifikasi.equalsIgnoreCase("ya")) {
            bonusSertifikasi = 500000;
        }

        totalKomisi = komisi + bonusSertifikasi;

        // menampilkan hasil
        System.out.println("Rincian Perhitungan Komisi:");
        System.out.println("Omzet: Rp " + omzet);
        System.out.println("Rating: " + rating);
        System.out.println("Komisi awal: Rp " + komisi);
        if (bonusSertifikasi > 0) {
            System.out.println("Bonus sertifikasi: Rp " + bonusSertifikasi);
        }
        System.out.println("Total komisi: Rp " + totalKomisi);

        sc.close();
    }
}
