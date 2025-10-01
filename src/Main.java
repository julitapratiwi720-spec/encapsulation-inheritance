import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean lanjut = true;
        while (lanjut) {
            tampilkanMenu();
            int pilihan = bacaInt("Pilih jenis hewan (1-5): ");
            switch (pilihan) {
                case 1 -> buatKucingAnggora();
                case 2 -> buatKucingPersia();
                case 3 -> buatAnjing();
                case 4 -> buatBurung();
                case 5 -> {
                    lanjut = false;
                    System.out.println("Terima kasih!");
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
            if (lanjut) {
                System.out.print("\nTekan Enter untuk lanjut...");
                sc.nextLine();
            }
        }
    }

    private static void tampilkanMenu() {
        System.out.println("\nSISTEM HEWAN PELIHARAAN");
        System.out.println("1. Kucing Anggora");
        System.out.println("2. Kucing Persia");
        System.out.println("3. Anjing");
        System.out.println("4. Burung");
        System.out.println("5. Keluar");
    }

    // Helper Input
    private static String bacaString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int bacaInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka bulat!");
            }
        }
    }

    private static boolean bacaBoolean(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/t): ");
            String in = sc.nextLine().trim().toLowerCase();
            if (in.equals("y")) return true;
            if (in.equals("t")) return false;
            System.out.println("Jawab y atau t.");
        }
    }

    //buat objek
    private static void buatKucingAnggora() {
        String nama = bacaString("Nama kucing: ");
        int umur = bacaInt("Umur (tahun): ");
        boolean panjang = bacaBoolean("Bulu panjang?");
        KucingAnggora ka = new KucingAnggora(nama, umur, panjang);
        ka.infoKucing();
        ka.suara();
        ka.grooming();
    }

    private static void buatKucingPersia() {
        String nama = bacaString("Nama kucing: ");
        int umur = bacaInt("Umur (tahun): ");
        boolean pendek = bacaBoolean("Bulu pendek?");
        KucingPersia kp = new KucingPersia(nama, umur, pendek);
        kp.infoKucing();
        kp.suara();
        kp.grooming();
    }

    private static void buatAnjing() {
        String nama = bacaString("Nama anjing: ");
        int umur = bacaInt("Umur (tahun): ");
        String jenis = bacaString("Jenis anjing: ");
        Anjing a = new Anjing(nama, umur, jenis);
        a.infoAnjing();
        a.suara();
    }

    private static void buatBurung() {
        String nama = bacaString("Nama burung: ");
        int umur = bacaInt("Umur (tahun): ");
        String warna = bacaString("Warna bulu: ");
        Burung b = new Burung(nama, umur, warna);
        b.infoBurung();
        b.suara();
    }
}