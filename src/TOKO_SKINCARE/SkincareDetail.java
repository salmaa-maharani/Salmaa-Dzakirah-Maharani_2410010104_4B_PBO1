// Inheritance - SkincareDetail mewarisi class Skincare
public class SkincareDetail extends Skincare {

    private String jenisProduk;   // contoh: Moisturizer, Serum, Toner
    private int stok;

    // Constructor - memanggil constructor parent dengan super()
    public SkincareDetail(String namaProduk, String merek, double harga, String jenisProduk, int stok) {
        super(namaProduk, merek, harga);
        this.jenisProduk = jenisProduk;
        this.stok = stok;
    }

    // Setter tambahan
    public void setJenisProduk(String jenisProduk) {
        this.jenisProduk = jenisProduk;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Getter tambahan
    public String getJenisProduk() {
        return jenisProduk;
    }

    public int getStok() {
        return stok;
    }

    // Seleksi if-else - mengecek status stok
    public String getStatusStok() {
        if (stok > 10) {
            return "Stok Tersedia";
        } else if (stok > 0) {
            return "Stok Terbatas";
        } else {
            return "Habis";
        }
    }

    // Hitung total harga
    public double hitungTotal(int jumlah) {
        return getHarga() * jumlah;
    }

    // Override - Polymorphism Overriding
    @Override
    public String displayInfo() {
        return "Nama    : " + getNamaProduk()
             + "\nMerek   : " + getMerek()
             + "\nJenis   : " + jenisProduk
             + "\nHarga   : Rp" + String.format("%.0f", getHarga())
             + "\nStok    : " + stok + " (" + getStatusStok() + ")";
    }
}