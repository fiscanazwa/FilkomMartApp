package filkommartapp;

import java.util.ArrayList;
import java.util.Scanner;

// ===== Class Barang =====
class Barang {
    private String nama;
    private double hargaSatuan;
    private int jumlah;

    public Barang(String nama, double hargaSatuan, int jumlah) {
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
        this.jumlah = jumlah;
    }

    public String getNama() {
        return nama;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getTotalHarga() {
        return hargaSatuan * jumlah;
    }
}

// ===== Class Transaksi =====
class Transaksi {
    private ArrayList<Barang> daftarBarang;

    public Transaksi() {
        daftarBarang = new ArrayList<>();
    }

    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
    }

    public void cetakStruk() {
        double totalBelanja = 0;
        System.out.println("\n========== STRUK BELANJA FILKOMMART ==========");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Nama Barang", "Harga", "Jumlah", "Total");

        for (Barang b : daftarBarang) {
            double total = b.getTotalHarga();
            totalBelanja += total;
            System.out.printf("%-20s %-10.2f %-10d %-10.2f\n",
                    b.getNama(), b.getHargaSatuan(), b.getJumlah(), total);
        }

        System.out.println("----------------------------------------------");
        System.out.printf("TOTAL BELANJA: Rp %.2f\n", totalBelanja);
        System.out.println("==============================================");
    }
}

// ===== Class Utama =====
public class FilkomMartApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Transaksi transaksi = new Transaksi();

        System.out.print("Masukkan jumlah barang yang dibeli: ");
        int jumlahBarang = input.nextInt();
        input.nextLine(); // bersihkan buffer

        for (int i = 0; i < jumlahBarang; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            System.out.print("Nama barang: ");
            String nama = input.nextLine();
            System.out.print("Harga satuan: ");
            double harga = input.nextDouble();
            System.out.print("Jumlah: ");
            int qty = input.nextInt();
            input.nextLine(); // bersihkan buffer

            Barang barang = new Barang(nama, harga, qty);
            transaksi.tambahBarang(barang);
        }

        transaksi.cetakStruk();
        input.close();
    }
}
