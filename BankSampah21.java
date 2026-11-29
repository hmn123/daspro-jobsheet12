import java.util.Scanner;

public class BankSampah21 {
    static Scanner sc = new Scanner(System.in);
    static double bacaDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
    }

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            setoran[i] = bacaDouble("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== Data Setoran ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        final double HARGA_PER_KG = 3000;

        int n;
        do {
            System.out.print("Masukkan jumlah nasabah (N): ");
            n = Integer.parseInt(sc.nextLine().trim());
            if (n <= 0) {
                System.out.println("Jumlah nasabah harus lebih dari 0.");
            }
        } while (n <= 0);

        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\nTotal setoran seluruh nasabah: " + totalSetoran(setoran) + " kg");

        System.out.println("\n=== Saldo Nasabah (Rp3.000 per kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.println("\nNasabah dengan setoran terbanyak: nasabah ke-" + (idx + 1)
                + " (" + setoran[idx] + " kg)");

        sc.close();
    }
}
