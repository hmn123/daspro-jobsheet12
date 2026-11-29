import java.util.Scanner;

public class Kafe21 {

    // Percobaan 1-2: fungsi Menu dengan parameter
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    // Percobaan 1, pertanyaan 1: fungsi tanpa parameter yang mengembalikan nilai
    public static int jumlahMenu() {
        return 6;
    }

    // Percobaan 3: fungsi dengan nilai kembalian
    public static int hitungTotalHarga21(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    // Percobaan 3, pertanyaan 4: hitung nominal diskon
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;

        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else if (!kodePromo.equals("-")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persen += 10; 
        }

        return total * persen / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Member (y/n): ");
        boolean isMember = sc.next().equalsIgnoreCase("y");
        System.out.print("Jam kunjung: ");
        int jam = sc.nextInt();

        Menu(nama, isMember, jam);

        int total = 0;
        while (true) {
            System.out.print("\nMasukkan nomor menu (0 = selesai): ");
            int pilihanMenu = sc.nextInt();
            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > jumlahMenu()) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();

            total += hitungTotalHarga21(pilihanMenu, banyakItem);
        }

        System.out.print("Kode promo (isi - jika tidak ada): ");
        String kode = sc.next();
        int diskon = hitungDiskon(total, kode, isMember);

        System.out.println("Total harga : Rp" + total);
        System.out.println("Diskon      : Rp" + diskon);
        System.out.println("Total bayar : Rp" + (total - diskon));

        sc.close();
    }
}
