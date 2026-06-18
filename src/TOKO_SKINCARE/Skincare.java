public class Skincare {

    // Atribut - ditulis private untuk Encapsulation
    private String namaProduk;
    private String merek;
    private double harga;

    // Constructor
    public Skincare(String namaProduk, String merek, double harga) {
        this.namaProduk = namaProduk;
        this.merek = merek;
        this.harga = harga;
    }

    // Mutator (Setter)
    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public void setMerek(String merek) {
        this.merek = merek;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Accessor (Getter)
    public String getNamaProduk() {
        return namaProduk;
    }

    public String getMerek() {
        return merek;
    }

    public double getHarga() {
        return harga;
    }

    // displayInfo dasar
    public String displayInfo() {
        return "Produk: " + namaProduk + " | Merek: " + merek + " | Harga: Rp" + harga;
    }

    // Overloading - Polymorphism (method sama, parameter berbeda)
    public String displayInfo(int jumlah) {
        return displayInfo() + " | Jumlah Beli: " + jumlah;
    }
}