import java.util.Scanner;

public class bilanganTerkecil18 {
    public static void main(String[] args) {
        // Deklarasi variabel
        Scanner sc = new Scanner(System.in);
        int angka1, angka2, angka3;
        
        // Input dari pengguna
        System.out.print("Masukkan angka pertama: ");
        angka1 = sc.nextInt();
        
        System.out.print("Masukkan angka kedua: ");
        angka2 = sc.nextInt();
        
        System.out.print("Masukkan angka ketiga: ");
        angka3 = sc.nextInt();
        
        // Menentukan angka terkecil
        if (angka1 <= angka2 && angka1 <= angka3) {
            if (angka1 == angka2 || angka1 == angka3) {
                System.out.println("Ada beberapa angka terkecil: " + angka1);
            } else {
                System.out.println("Angka terkecil adalah: " + angka1);
            }
        } else if (angka2 <= angka1 && angka2 <= angka3) {
            if (angka2 == angka1 || angka2 == angka3) {
                System.out.println("Ada beberapa angka terkecil: " + angka2);
            } else {
                System.out.println("Angka terkecil adalah: " + angka2);
            }
        } else {
            if (angka3 == angka1 || angka3 == angka2) {
                System.out.println("Ada beberapa angka terkecil: " + angka3);
            } else {
                System.out.println("Angka terkecil adalah: " + angka3);
            }
        }
        sc.close();
    }
}
