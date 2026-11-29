import java.util.Scanner;

public class B_RekapLaundry21 {
    static Scanner sc = new Scanner(System.in);

    static int bacaInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine().trim());
    }

    // Input nama layanan dan harga per kg untuk setiap layanan
    static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine().trim();
            harga[i] = bacaInt("Harga per kg " + layanan[i] + " (Rp): ");
        }
    }

    // Input berat cucian tiap layanan untuk tiap hari
    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = bacaInt("Berat " + layanan[i] + " " + hari[j] + " (kg): ");
            }
        }
    }

    // Tampilkan seluruh data dalam bentuk tabel
    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        System.out.printf("%-15s%-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%11s", h);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%11d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    // Mengembalikan indeks hari dengan total berat cucian terbesar
    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== Pendapatan per Layanan ===");
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + ": Rp" + pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        int jumlahLayanan;
        do {
            jumlahLayanan = bacaInt("Masukkan jumlah layanan: ");
        } while (jumlahLayanan <= 0);

        int jumlahHari;
        do {
            jumlahHari = bacaInt("Masukkan jumlah hari: ");
        } while (jumlahHari <= 0);

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        String[] hari = new String[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(layanan, harga);
        inputData(data, layanan, hari);

        tampilTabel(data, layanan, harga, hari);

        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        tampilPendapatan(data, layanan, harga);

        sc.close();
    }
}
