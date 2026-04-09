import java.util.Scanner;

public class Parkir_test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Sistem Perhitungan Tarif Parkir ---");
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenisKendaraan = scanner.nextLine().toLowerCase();
        
        System.out.print("Masukkan lama parkir (jam): ");
        int lamaParkir = scanner.nextInt();
        
        int totalTarif = 0;
        
        if (lamaParkir > 0) {
            if (jenisKendaraan.equals("mobil")) {
                totalTarif = 5000;
                if (lamaParkir > 1) {
                    totalTarif += (lamaParkir - 1) * 3000;
                }
                System.out.println("Total tarif parkir untuk Mobil selama " + lamaParkir + " jam adalah: Rp " + totalTarif);
            } else if (jenisKendaraan.equals("motor")) {
                totalTarif = 3000;
                if (lamaParkir > 1) {
                    totalTarif += (lamaParkir - 1) * 2000;
                }
                System.out.println("Total tarif parkir untuk Motor selama " + lamaParkir + " jam adalah: Rp " + totalTarif);
            } else {
                System.out.println("Jenis kendaraan tidak valid. Silakan masukkan 'mobil' atau 'motor'.");
            }
        } else {
            System.out.println("Lama parkir tidak boleh 0 atau kurang.");
        }
        
        scanner.close();
    }
}
