import java.util.Scanner;

public class ZonaDetakJantung18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan usia (tahun): ");
        int usia = input.nextInt();
        
        System.out.print("Masukkan detak jantung saat latihan (HR): ");
        int HR = input.nextInt();
    
        int MHR = 220 - usia;
        double persenMHR = (double) HR / MHR * 100;
        
        String kategori;
        String saran;
        
        if (persenMHR < 50) {
            kategori = "Sangat ringan";
            saran = "Tingkatkan latihan Anda";
        } else if (persenMHR < 60) {
            kategori = "Ringan";
            saran = "Bagus untuk pemula";
        } else if (persenMHR < 70) {
            kategori = "Sedang";
            saran = "Zona baik untuk bakar lemak";
        } else if (persenMHR <= 85) {
            kategori = "Kuat";
            saran = "Meningkatkan kapasitas";
        } else {
            kategori = "Sangat berat";
            saran = "Kurangi intensitas, risiko tinggi!";
        }
        
        // Menampilkan hasil
        System.out.println("Detak Jantung Maksimal (MHR): " + MHR + " bpm");
        System.out.printf("Persentase MHR: %.1f%%\n", persenMHR);
        System.out.println("Kategori : " + kategori);
        System.out.println("Saran: " + saran);
        
        input.close();
    }
}