import java.util.Scanner;

public class TokoSkincare {

    public static void main(String[] args) {

        // IO Sederhana - Scanner untuk input dari keyboard
        Scanner scanner = new Scanner(System.in);

        // Array - menyimpan 3 produk skincare
        SkincareDetail[] daftarProduk = new SkincareDetail[3];

        System.out.println("=========================================");
        System.out.println("      APLIKASI TOKO SKINCARE");
        System.out.println("=========================================");
        System.out.println();

        // Perulangan - input data produk
        System.out.println("--- Input Data Produk ---");
        for (int i = 0; i < daftarProduk.length; i++) {
            System.out.println("\nProduk Skincare ke-" + (i + 1) + ":");

            // Error Handling
            try {
                System.out.print("Nama Produk  : ");
                String nama = scanner.nextLine();

                System.out.print("Merek        : ");
                String merek = scanner.nextLine();

                System.out.print("Jenis Produk : ");
                String jenis = scanner.nextLine();

                System.out.print("Harga (Rp)   : ");
                double harga = Double.parseDouble(scanner.nextLine());

                System.out.print("Stok         : ");
                int stok = Integer.parseInt(scanner.nextLine());

                // Membuat Object baru
                daftarProduk[i] = new SkincareDetail(nama, merek, harga, jenis, stok);
                System.out.println("[OK] Produk berhasil ditambahkan!");

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Harga dan stok harus berupa angka!");
                System.out.println("Detail error: " + e.getMessage());
                i--; // ulangi input produk yang sama
            }
        }

        // Tampilkan semua produk
        System.out.println("\n=========================================");
        System.out.println("        KATALOG PRODUK SKINCARE");
        System.out.println("=========================================");

        for (int i = 0; i < daftarProduk.length; i++) {
            System.out.println("\n--- Produk #" + (i + 1) + " ---");
            System.out.println(daftarProduk[i].displayInfo());
        }

        // Proses Transaksi
        System.out.println("\n=========================================");
        System.out.println("           PROSES TRANSAKSI");
        System.out.println("=========================================");
        double totalBelanja = 0;

        try {
            // Perulangan ketiga - input jumlah beli
            for (int i = 0; i < daftarProduk.length; i++) {
                System.out.print("\nBeli " + daftarProduk[i].getNamaProduk() + " berapa banyak? ");
                int jumlahBeli = Integer.parseInt(scanner.nextLine());

                // Seleksi switch - cek status stok
                switch (daftarProduk[i].getStatusStok()) {
                    case "Habis":
                        System.out.println("[INFO] Maaf, stok produk ini habis.");
                        break;

                    case "Stok Terbatas":
                        if (jumlahBeli <= daftarProduk[i].getStok()) {
                            double subtotal1 = daftarProduk[i].hitungTotal(jumlahBeli);
                            totalBelanja += subtotal1;
                            // Overloading displayInfo(int) - Polymorphism
                            System.out.println(daftarProduk[i].displayInfo(jumlahBeli));
                            System.out.println("Subtotal: Rp" + String.format("%.0f", subtotal1));
                        } else {
                            System.out.println("[INFO] Jumlah melebihi stok tersedia: " + daftarProduk[i].getStok());
                        }
                        break;

                    default: // Stok Tersedia
                        double subtotal2 = daftarProduk[i].hitungTotal(jumlahBeli);
                        totalBelanja += subtotal2;
                        System.out.println(daftarProduk[i].displayInfo(jumlahBeli));
                        System.out.println("Subtotal: Rp" + String.format("%.0f", subtotal2));
                        break;
                }
            }

            // Tampilkan total
            System.out.println("\n=========================================");
            System.out.println("TOTAL BELANJA: Rp" + String.format("%.0f", totalBelanja));
            System.out.println("=========================================");

            System.out.print("Masukkan uang pembayaran: Rp");
            double bayar = Double.parseDouble(scanner.nextLine());

            // Seleksi if-else untuk cek uang cukup
            if (bayar < totalBelanja) {
                System.out.println("[ERROR] Uang tidak cukup!");
            } else {
                double kembalian = bayar - totalBelanja;
                System.out.println("Kembalian: Rp" + String.format("%.0f", kembalian));
                System.out.println("\nTerima kasih sudah berbelanja di Toko Skincare!");
            }

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input tidak valid: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[ERROR] Terjadi kesalahan: " + e.getMessage());
        }

        scanner.close();
    }
}