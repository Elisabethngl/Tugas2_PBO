import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM ANALISIS NILAI MAHASISWA ===");
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah_mahasiswa = scanner.nextInt();

        
        double[] nilai_mahasiswa = new double[jumlah_mahasiswa];

        for (int i = 0; i < jumlah_mahasiswa; i++) {
            boolean valid = false;
            while (!valid) {
                System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                double input = scanner.nextDouble();

                if (input >= 0 && input <= 100) {
                    nilai_mahasiswa[i] = input;
                    valid = true;
                } else {
                    System.out.println("Nilai tidak valid! Masukkan antara 0-100.");
                }
            }
        }

        double total = 0;
        double tertinggi = nilai_mahasiswa[0];
        double terendah = nilai_mahasiswa[0];
        int jumlah_lulus = 0;

        for (double nilai : nilai_mahasiswa) {
            total += nilai;
            if (nilai > tertinggi) tertinggi = nilai;
            if (nilai < terendah) terendah = nilai;
            if (nilai > 75) jumlah_lulus++;
        }

        double ratarata = total / jumlah_mahasiswa;

        int diatas_ratarata = 0;
        for (double nilai : nilai_mahasiswa) {
            if (nilai > ratarata) {
                diatas_ratarata++;
            }
        }

        System.out.println("\n--- HASIL ANALISIS ---");
        for (int i = 0; i < jumlah_mahasiswa; i++) {
            String status = (nilai_mahasiswa[i] > 75) ? "Lulus" : "Tidak Lulus";
            System.out.println("Mahasiswa " + (i + 1) + ": " + (int)nilai_mahasiswa[i] + " (" + status + ")");
        }

        System.out.println("-----------------------");
        System.out.printf("Nilai Rata-rata: %.2f\n", ratarata);
        System.out.println("Nilai Tertinggi: " + (int)tertinggi);
        System.out.println("Nilai Terendah : " + (int)terendah);
        System.out.println("Jumlah Mahasiswa Lulus: " + jumlah_lulus);
        System.out.println("Jumlah Mahasiswa di Atas Rata-rata: " + diatas_ratarata);
        System.out.println("===============================");
        
        scanner.close();
    }
}