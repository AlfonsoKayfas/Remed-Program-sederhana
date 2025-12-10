import java.util.Scanner;

public class RemedProgramsederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Meminta angka pertama
        System.out.print("Masukkan angka pertama: ");
        int angka1 = input.nextInt();

        // Meminta angka kedua
        System.out.print("Masukkan angka kedua: ");
        int angka2 = input.nextInt();

        // Menghitung jumlah
        int hasil = angka1 + angka2;

        // Menampilkan hasil
        System.out.println("Hasil penjumlahan: " + hasil);
    }
}
