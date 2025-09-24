// Nama : Musyaffa Falih Suryono
// NIM  : L0124113

import java.util.ArrayList;

public class PPBO_02_L0124113 {
    public static void main(String[] args) {
//        Inisialisasi Object Toko
        Toko tokoKita = new Toko(500000);
        tokoKita.tampilkanStatusToko();

        // Simulasi transaksi
        tokoKita.jualBarang("Buku Tulis", 10);
        tokoKita.jualBarang("Pensil 2B", 5);
        tokoKita.jualBarang("Penghapus", 100); // Gagal
        tokoKita.tampilkanStatusToko();

        // Simulasi restok
        tokoKita.restokBarang("Buku Tulis", 20);
        tokoKita.restokBarang("Spidol", 10); //  Gagal
        tokoKita.tampilkanStatusToko();
    }
}

class Barang {
    String nama;
    int harga;
    int stok;
    //    CONSTRUCTOR
    public Barang(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    //    METHOD
    public void tampilkanDetail() {
        System.out.println(" - " + this.nama + " | Harga: Rp" + this.harga + " | Stok: " + this.stok);
    }
}


class Toko {
    private ArrayList<Barang> daftarBarang;
    private static int totalTransaksiPenjualan = 0;
    private int uangKas;
    private final double PAJAK_PPN = 0.11;

    //    CONSTRUCTOR
    public Toko(int modalAwal) {
        this.uangKas = modalAwal;
        this.daftarBarang = new ArrayList<>();
        inisialisasiBarang();
    }

    //    METHOD
    private void inisialisasiBarang() {
        daftarBarang.add(new Barang("Buku Tulis", 5000, 50));
        daftarBarang.add(new Barang("Pensil 2B", 2500, 100));
        daftarBarang.add(new Barang("Penghapus", 1500, 75));
        daftarBarang.add(new Barang("Penggaris", 3000, 40));
    }

    public void jualBarang(String namaBarang, int jumlahBeli) {
        System.out.println("\n--- Menerima Pesanan: " + jumlahBeli + " " + namaBarang + " ---");
        for (Barang barang : daftarBarang) {
//            Validasi nama dan stok barang
            if (barang.nama.equalsIgnoreCase(namaBarang)) {
                if (barang.stok >= jumlahBeli) {
//                    Variabel penghitung total belanja
                    int totalBelanja = barang.harga * jumlahBeli;
                    int pajak = (int) (totalBelanja * PAJAK_PPN);
                    int totalBayar = totalBelanja + pajak;

//                    Proses penjualan barang
                    barang.stok -= jumlahBeli;
                    this.uangKas += totalBayar;
                    totalTransaksiPenjualan++;

//                    Pencetakan Kuitansi
                    System.out.println("Detail Pembelian:");
                    System.out.println("Harga Satuan  : Rp" + barang.harga);
                    System.out.println("Total Belanja : Rp" + totalBelanja);
                    System.out.println("PPN (11%)     : Rp" + pajak);
                    System.out.println("------------------------- +");
                    System.out.println("Total Bayar   : Rp" + totalBayar);
                    System.out.println(">>> Transaksi Berhasil! <<<");
                } else {
                    System.out.println("Transaksi Gagal: Stok " + namaBarang + " tidak mencukupi.");
                }
                return;
            }
        }
        System.out.println("Transaksi Gagal: Barang '" + namaBarang + "' tidak ditemukan.");
    }

    public void restokBarang(String namaBarang, int jumlahRestok) {
        System.out.println("\n--- Melakukan Restok: " + jumlahRestok + " " + namaBarang + " ---");
        for (Barang barang : daftarBarang) {
            if (barang.nama.equalsIgnoreCase(namaBarang)) {
                barang.stok += jumlahRestok;
                System.out.println("Restok " + namaBarang + " berhasil. Stok sekarang: " + barang.stok);
                return;
            }
        }
        System.out.println("Restok Gagal: Barang '" + namaBarang + "' tidak ditemukan untuk di-restok.");
    }

    public void tampilkanStatusToko() {
        System.out.println("\n================ STATUS TOKO TERKINI ================");
        System.out.println("Total Uang Kas: Rp" + this.uangKas);
        System.out.println("Total Transaksi Penjualan: " + totalTransaksiPenjualan + " kali");
        System.out.println("\nDaftar Inventaris Barang:");
        for (Barang barang : daftarBarang) {
            barang.tampilkanDetail();
        }
        System.out.println("====================================================");
    }
}
