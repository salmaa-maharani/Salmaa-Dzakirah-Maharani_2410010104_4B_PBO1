# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi toko skincare sederhana menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini mensimulasikan sistem kasir toko skincare. Pengguna dapat memasukkan data produk skincare seperti nama produk, merek, jenis produk, harga, dan stok. Program kemudian memproses transaksi pembelian, menghitung total belanja, dan mengembalikan jumlah kembalian kepada pelanggan secara otomatis.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Skincare`, `SkincareDetail`, dan `TokoSkincare` adalah contoh dari class.

```bash
public class Skincare {
    ...
}

public class SkincareDetail extends Skincare {
    ...
}

public class TokoSkincare {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `daftarProduk[i] = new SkincareDetail(nama, merek, harga, jenis, stok);` adalah contoh pembuatan object.

```bash
daftarProduk[i] = new SkincareDetail(nama, merek, harga, jenis, stok);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `namaProduk`, `merek`, `harga`, `jenisProduk`, dan `stok` adalah contoh atribut.

```bash
private String namaProduk;
private String merek;
private double harga;
private String jenisProduk;
private int stok;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Skincare` dan `SkincareDetail`.

```bash
public Skincare(String namaProduk, String merek, double harga) {
    this.namaProduk = namaProduk;
    this.merek = merek;
    this.harga = harga;
}

public SkincareDetail(String namaProduk, String merek, double harga, String jenisProduk, int stok) {
    super(namaProduk, merek, harga);
    this.jenisProduk = jenisProduk;
    this.stok = stok;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNamaProduk`, `setMerek`, `setHarga`, `setJenisProduk`, dan `setStok` adalah contoh method mutator.

```bash
public void setNamaProduk(String namaProduk) {
    this.namaProduk = namaProduk;
}

public void setMerek(String merek) {
    this.merek = merek;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNamaProduk`, `getMerek`, `getHarga`, `getJenisProduk`, `getStok`, dan `getStatusStok` adalah contoh method accessor.

```bash
public String getNamaProduk() {
    return namaProduk;
}

public String getMerek() {
    return merek;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut `namaProduk`, `merek`, dan `harga` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String namaProduk;
private String merek;
private double harga;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `SkincareDetail` mewarisi `Skincare` dengan sintaks `extends`.

```bash
public class SkincareDetail extends Skincare {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `displayInfo(int jumlah)` di `Skincare` merupakan overloading method `displayInfo` dan `displayInfo` di `SkincareDetail` merupakan override dari method `displayInfo` di `Skincare`.

```bash
public String displayInfo(int jumlah) {
    return displayInfo() + " | Jumlah Beli: " + jumlah;
}

@Override
public String displayInfo() {
    return "Nama    : " + getNamaProduk()
         + "\nMerek   : " + getMerek()
         + "\nJenis   : " + jenisProduk
         + "\nHarga   : Rp" + String.format("%.0f", getHarga())
         + "\nStok    : " + stok + " (" + getStatusStok() + ")";
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `getStatusStok` dan seleksi `switch` dalam proses transaksi.

```bash
public String getStatusStok() {
    if (stok > 10) {
        return "Stok Tersedia";
    } else if (stok > 0) {
        return "Stok Terbatas";
    } else {
        return "Habis";
    }
}

switch (daftarProduk[i].getStatusStok()) {
    case "Habis": ...
    case "Stok Terbatas": ...
    default: ...
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk meminta input dan menampilkan data.

```bash
for (int i = 0; i < daftarProduk.length; i++) {
    ...
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```bash
Scanner scanner = new Scanner(System.in);
System.out.print("Nama Produk  : ");
String nama = scanner.nextLine();

System.out.println("\nKatalog Produk Skincare:");
System.out.println(daftarProduk[i].displayInfo());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `SkincareDetail[] daftarProduk = new SkincareDetail[3];` adalah contoh penggunaan array.

```bash
SkincareDetail[] daftarProduk = new SkincareDetail[3];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error input yang tidak valid.

```bash
try {
    double harga = Double.parseDouble(scanner.nextLine());
    int stok = Integer.parseInt(scanner.nextLine());
} catch (NumberFormatException e) {
    System.out.println("[ERROR] Harga dan stok harus berupa angka!");
    System.out.println("Detail error: " + e.getMessage());
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Salmaa Dzakirah Maharani
NPM: 2410010104
