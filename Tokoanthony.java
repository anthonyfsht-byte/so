/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tokoanthony;

/**
 *
 * @author anthony
 */
import java.util.*;

public class Tokoanthony {
    
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Map<String, Map<String, Integer>> katalog = new HashMap<>();

            // 1. Beras
            Map<String, Integer> beras = new HashMap<>();
            beras.put("Beras Pandan Wangi 5kg", 75000);
            beras.put("Beras Rojolele 5kg", 72000);
            beras.put("Beras Setra Ramos 5kg", 68000);
            beras.put("Beras Mentik 5kg", 70000);
            beras.put("Beras IR42 5kg", 65000);
            beras.put("Beras Pulen 5kg", 74000);
            beras.put("Beras Merah 2kg", 60000);
            beras.put("Beras Hitam 2kg", 65000);
            beras.put("Beras Organik 5kg", 80000);
            beras.put("Beras Premium 5kg", 85000);
            katalog.put("Beras", beras);

            // 2. Minyak Goreng
            Map<String, Integer> minyak = new HashMap<>();
            minyak.put("Bimoli 2L", 38000);
            minyak.put("Filma 2L", 37000);
            minyak.put("Sania 2L", 36000);
            minyak.put("Tropical 2L", 36500);
            minyak.put("Fortune 2L", 35500);
            minyak.put("SunCo 2L", 37000);
            minyak.put("Rose Brand 2L", 36000);
            minyak.put("Kunci Mas 2L", 37500);
            minyak.put("Hemart 2L", 35000);
            minyak.put("Oryza 2L", 39000);
            katalog.put("Minyak Goreng", minyak);

            // 3. Sayur
            Map<String, Integer> sayur = new HashMap<>();
            sayur.put("Wortel 1kg", 15000);
            sayur.put("Kol 1kg", 12000);
            sayur.put("Bayam 1ikat", 5000);
            sayur.put("Kangkung 1ikat", 5000);
            sayur.put("Tomat 1kg", 14000);
            sayur.put("Cabai Merah 1kg", 40000);
            sayur.put("Cabai Rawit 1kg", 45000);
            sayur.put("Bawang Merah 1kg", 35000);
            sayur.put("Bawang Putih 1kg", 32000);
            sayur.put("Kentang 1kg", 18000);
            katalog.put("Sayur", sayur);

            // 4. Ikan
            Map<String, Integer> ikan = new HashMap<>();
            ikan.put("Ikan Lele 1kg", 25000);
            ikan.put("Ikan Gurame 1kg", 45000);
            ikan.put("Ikan Nila 1kg", 35000);
            ikan.put("Ikan Mujair 1kg", 30000);
            ikan.put("Ikan Kembung 1kg", 40000);
            ikan.put("Ikan Tongkol 1kg", 38000);
            ikan.put("Ikan Tuna 1kg", 50000);
            ikan.put("Ikan Kakap 1kg", 55000);
            ikan.put("Ikan Bandeng 1kg", 33000);
            ikan.put("Ikan Mas 1kg", 34000);
            katalog.put("Ikan", ikan);

            // 5. Bumbu Dapur
            Map<String, Integer> bumbu = new HashMap<>();
            bumbu.put("Garam 500gr", 4000);
            bumbu.put("Gula 1kg", 14000);
            bumbu.put("Kecap Manis 600ml", 16000);
            bumbu.put("Saos Tomat 600ml", 15000);
            bumbu.put("Saos Sambal 600ml", 15000);
            bumbu.put("Penyedap Rasa 500gr", 12000);
            bumbu.put("Lada Putih 100gr", 18000);
            bumbu.put("Ketumbar 100gr", 10000);
            bumbu.put("Lengkuas 1kg", 16000);
            bumbu.put("Kunyit 1kg", 15000);
            katalog.put("Bumbu Dapur", bumbu);

            // ==============================
            // PEMBELIAN
            // ==============================
            System.out.println("=== TOKO KEBUTUHAN HARIAN ===");
            System.out.println("Daftar Kategori:");
            for (String kategori : katalog.keySet()) {
                System.out.println("- " + kategori);
            }

            List<String> daftarBelanja = new ArrayList<>();
            double totalBelanja = 0;
            int totalItem = 0;
            Set<String> kategoriDibeli = new HashSet<>();

            while (true) {
                System.out.print("\nMasukkan kategori (atau ketik 'selesai'): ");
                String kategori = input.nextLine();

                if (kategori.equalsIgnoreCase("selesai")) break;
                if (!katalog.containsKey(kategori)) {
                    System.out.println("Kategori tidak ditemukan!");
                    continue;
                }

                Map<String, Integer> daftarItem = katalog.get(kategori);
                System.out.println("\nDaftar barang di kategori " + kategori + ":");
                for (String item : daftarItem.keySet()) {
                    System.out.println("- " + item + " : Rp " + daftarItem.get(item));
                }

                System.out.print("Masukkan nama barang: ");
                String barang = input.nextLine();

                if (!daftarItem.containsKey(barang)) {
                    System.out.println("Barang tidak ditemukan!");
                    continue;
                }

                System.out.print("Masukkan jumlah: ");
                int jumlah = input.nextInt();
                input.nextLine(); // bersihkan buffer

                int harga = daftarItem.get(barang);
                double total = harga * jumlah;

                daftarBelanja.add(barang + " x" + jumlah + " = Rp " + total);
                totalBelanja += total;
                totalItem += jumlah;
                kategoriDibeli.add(kategori);

                System.out.println("Barang ditambahkan ke keranjang!");
            }

            // ==============================
            // DISKON
            // ==============================
            double diskon = 0;
            if (totalItem > 3 && kategoriDibeli.size() >= 2 && totalBelanja >= 200000) {
                diskon = 0.10 * totalBelanja;
            }

            double totalAkhir = totalBelanja - diskon;

            // ==============================
            // STRUK BELANJA
            // ==============================
            System.out.println("\n=== STRUK BELANJA ===");
            for (String item : daftarBelanja) {
                System.out.println(item);
            }
            System.out.println("-----------------------");
            System.out.println("Total Item: " + totalItem);
            System.out.println("Kategori Berbeda: " + kategoriDibeli.size());
            System.out.println("Total Belanja: Rp " + totalBelanja);
            System.out.println("Diskon: Rp " + diskon);
            System.out.println("Total Bayar: Rp " + totalAkhir);
            System.out.println("=======================");
            System.out.println("Terima kasih sudah berbelanja!");
        }
    }
    
}
