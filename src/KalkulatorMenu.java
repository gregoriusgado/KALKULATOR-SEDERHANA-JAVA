import java.util.ArrayList;
import java.util.Scanner;

/**
 * Aplikasi kalkulator sederhana berbasis terminal (console).
 * <p>
 * Program menampilkan menu berulang, membaca pilihan dan angka dari pengguna,
 * lalu memanggil method perhitungan sesuai pilihan. Hasil operasi tertentu
 * disimpan dalam riwayat dan dapat ditampilkan kembali.
 * </p>
 */

public class KalkulatorMenu {
    /**
     * Menyimpan hasil operasi yang berhasil dicatat selama program berjalan.
     * Data akan hilang ketika program ditutup.
     */
    static ArrayList<String> riwayat = new ArrayList<>();

    /**
     * Titik masuk aplikasi kalkulator.
     * Method ini mengatur alur utama berupa tampilan menu, pembacaan input,
     * pemilihan operasi, dan pengulangan sampai pengguna memilih keluar.
     *
     * @param args argumen baris perintah (belum digunakan oleh aplikasi ini)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        do {
            // Tampilkan daftar menu pada setiap putaran loop.
            tampilkanMenu();
            System.out.print("Masukkan pilihan : ");
            pilihan = input.nextInt();

            // Switch memilih aksi berdasarkan nomor menu yang dimasukkan.
            switch (pilihan) {
                case 1:
                    System.out.println("Angka Pertama: ");
                    double a = input.nextDouble();
                    System.out.println("Angka Kedua: ");
                    double b = input.nextDouble();
                    catat("Tambah", a + " + " + b + " = " + tambah(a, b));
                    break;
                case 2:
                    System.out.println("Angka Pertama: ");
                    a = input.nextDouble();
                    System.out.println("Angka Kedua:");
                    b = input.nextDouble();
                    catat("Kurang", a + " - " + b + " = " + kurang(a, b));
                    break;
                case 3:
                    System.out.println("Angka Pertama: ");
                    a = input.nextDouble();
                    System.out.println("Angka Kedua:");
                    b = input.nextDouble();
                    catat("Kali", a + " x " + b + " = " + kali(a, b));
                    break;
                case 4:
                    System.out.println("Angka Pertama: ");
                    a = input.nextDouble();
                    System.out.println("Angka Kedua:");
                    b = input.nextDouble();
                    // Pembagian oleh nol tidak memiliki hasil yang valid,
                    // sehingga operasi ini dicegah sebelum perhitungan dilakukan.
                    if (b == 0) {
                        System.out.println("Tidak bisa dibagi dengan nol!");
                    } else {
                        catat("Bagi", a + " / " + b + " = " + (a / b));
                    }
                    break;
                case 5:
                    System.out.println("Masukan Angka : ");
                    int n = input.nextInt();
                    // Operator ternary memilih teks "genap" atau "ganjil":
                    // jika sisa pembagian oleh 2 bernilai 0, angka genap.
                    String jenis = (n % 2 == 0) ? "genap" : "ganjil";
                    System.out.println(n + " adalah bilangan " + jenis);
                    break;
                case 6:
                    System.out.println("Masukan Angka (maks.20) : ");
                    int f = input.nextInt();
                    // Faktorial negatif tidak terdefinisi; batas 20 mencegah
                    // hasil melebihi kapasitas tipe long.
                    if (f < 0 || f > 20) {
                        System.out.println("Angka harus 0 sampai 20");
                    } else {
                        catat("faktorial", f + " ! = " + faktorial(f));
                    }
                    break;
                case 7:
                    System.out.print("Berapa banyak angka yang anda mau jumlahkan : ");
                    int number = input.nextInt();
                    int[] angka = new int[number];
                    for (int i = 0; i < number; i++) {
                        System.out.print("Angka ke- " + (i + 1) + " : ");
                        angka[i] = input.nextInt();
                    }
                    System.out.println("Hasil penjumlahan : " + jumlahkan(angka));
                    catat("Jumlahkan", "Penjumlahan bilangan " + number + " angka = " + jumlahkan(angka));
                    break;
                case 8:
                    tampilkanRiwayat();
                    break;
                case 0:
                    System.out.println("Terima kasih, sampai jumpa!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }

            // Menanyakan apakah pengguna ingin kembali ke menu jika pilihan bukan keluar.
            if (pilihan != 0) {
                System.out.println("Apakah ingin menampilkan menu lagi? (y/t) : ");
                String jawab = input.next();
                // Jika pengguna memilih tidak, hentikan perulangan menu.
                if (jawab.equalsIgnoreCase("t")) {
                    System.out.println("Terima kasih, sampai jumpa!");
                    pilihan = 0;   // supaya while (pilihan != 0) berhenti
                }
            }
        }
        // Pilihan 0 menghentikan perulangan dan menutup menu.
        while (pilihan != 0);


        input.close();
    }


    /**
     * Menampilkan daftar operasi yang dapat dipilih pengguna.
     */
    static void tampilkanMenu() {
        System.out.println("\n=== KALKULATOR MENU ===");
        System.out.println("1. Tambah");
        System.out.println("2. Kurang");
        System.out.println("3. Kali");
        System.out.println("4. Bagi");
        System.out.println("5. Cek ganjil/genap");
        System.out.println("6. Faktorial");
        System.out.println("7. Variable arguments");
        System.out.println("8. Lihat riwayat");
        System.out.println("0. Keluar");
    }

    /**
     * Menjumlahkan dua bilangan.
     *
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil penjumlahan {@code a + b}
     */
    static double tambah(double a, double b) {
        return a + b;
    }

    /**
     * Mengurangkan bilangan kedua dari bilangan pertama.
     *
     * @param a bilangan yang dikurangi
     * @param b bilangan pengurang
     * @return hasil pengurangan {@code a - b}
     */
    static double kurang(double a, double b) {
        return a - b;
    }

    /**
     * Mengalikan dua bilangan.
     *
     * @param a bilangan pertama
     * @param b bilangan kedua
     * @return hasil perkalian {@code a * b}
     */
    static double kali(double a, double b) {
        return a * b;
    }

    /**
     * Menghitung faktorial dengan rekursi.
     * <p>
     * Misalnya 5! = 5 x 4 x 3 x 2 x 1. Panggilan rekursif berhenti
     * pada basis n {@literal <=} 1 agar tidak terus memanggil dirinya sendiri.
     * </p>
     *
     * @param n bilangan yang akan dihitung faktorialnya
     * @return hasil faktorial dalam tipe {@code long}
     */
    static long faktorial(int n) {
        if (n <= 1) return 1;
        return n * faktorial(n - 1);
    }

    /**
     * Menjumlahkan sejumlah angka menggunakan parameter varargs.
     * Pemanggilan boleh menerima satu, beberapa, atau tanpa angka.
     *
     * @param angka kumpulan angka yang akan dijumlahkan
     * @return jumlah seluruh angka dalam parameter {@code angka}
     */
    static int jumlahkan(int... angka) {
        int total = 0;
        // Perulangan foreach membaca setiap nilai di dalam array angka.
        for (int x : angka) {
            total = total + x;
        }
        return total;

    }

    /**
     * Menampilkan hasil ke layar dan menambahkan riwayat operasi.
     *
     * @param jenis nama jenis operasi, misalnya "Tambah" atau "Bagi"
     * @param hasil teks lengkap perhitungan beserta jawabannya
     */
    static void catat(String jenis, String hasil) {
        System.out.println("Hasil: " + hasil);
        riwayat.add(jenis + " -> " + hasil);
    }

    /**
     * Menampilkan seluruh riwayat operasi dengan nomor urut.
     * Jika belum ada operasi yang dicatat, method menginformasikan
     * bahwa riwayat masih kosong.
     */
    static void tampilkanRiwayat() {
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada riwayat.");
            return;
        }
        // Perulangan for berjalan dari indeks 0 sampai data terakhir.
        for (int i = 0; i < riwayat.size(); i++) {
            System.out.println((i + 1) + ". " + riwayat.get(i));
        }
    }
}
