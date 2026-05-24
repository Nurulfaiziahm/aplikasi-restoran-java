import java.util.Scanner;

class Menu{
  String nama;
  int harga;
  String kategori;

  Menu(String nama, int harga, String kategori){
    this.nama = nama;
    this.harga = harga;
    this.kategori = kategori;
  }
}

public class Main {
  static Scanner input = new Scanner (System.in);
  static Menu[] daftarMenu = new Menu [50];
  static int jumlahMenu = 0;
  static Menu[] pesanan = new Menu [100];
  static int [] jumlahPesanan = new int [100];
  static int totalPesanan = 0;

  public static void main(String [] args) {
    menuAwal();
    int pilih;
    do {
      System.out.println("\n===== APLIKASI RESTORAN =====");
      System.out.println("1. Pemesanan");
      System.out.println("2. Kelola Menu");
      System.out.println("0. Keluar");
      System.out.print("Pilih : ");
      pilih = input.nextInt();

      switch (pilih) {
        case 1:
          pemesanan();
          break;
        case 2:
          kelolaMenu();
          break;
        case 0:
          System.out.println("Program selesai");
          break;
        default:
          System.out.println("Pilihan tidak valid. Silakan coba lagi.");
      }
    }
    while  (pilih != 0);
  }

  static void menuAwal(){
    tambahData(
      "Coto Makassar",
      15000,
      "Makanan"
    );
    tambahData(
      "Pallubasa",
      20000,
      "Makanan"
    );
    tambahData(
      "Sop Saudara",
      25000,
      "Makanan"
    );
    tambahData(
      "Sop Konro",
      30000,
      "Makanan"
    );
    tambahData(
      "Air Mineral",
      5000,
      "Minuman"
    );
    tambahData(
      "Es Teh",
      7000,
      "Minuman"
    );
    tambahData(
      "Es Jeruk",
      10000,
      "Minuman"
    );
    tambahData(
      "Es Campur",
      15000,
      "Minuman"
    );
  }

  static void tambahData(String nama, int harga, String kategori){
    daftarMenu[jumlahMenu++] = new Menu(nama, harga, kategori);
  }

  static void tampilMenu(){
    System.out.println("\n===== MAKANAN =====");
    for (int i = 0; i < jumlahMenu; i++) {
      if (daftarMenu[i].kategori.equalsIgnoreCase("Makanan")) {
        System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
      }
    }
    System.out.println("\n===== MINUMAN =====");
    for (int i = 0; i < jumlahMenu; i++) {
      if (daftarMenu[i].kategori.equalsIgnoreCase("Minuman")) {
        System.out.println((i + 1) + ". " + daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
      }
    }
  }
  
  static int cariIndex(Menu item){
    for (int i = 0; i < jumlahMenu; i++) {
      if (daftarMenu[i]==item) {
        return i;
      }
    }
    return -1;
  }
    static void pemesanan(){
    totalPesanan = 0;
    input.nextLine();
    while (true) {
      tampilMenu();
      System.out.print("\nMasukkan nomor menu yang ingin dipesan (0 untuk selesai): ");
      int nomor = input.nextInt();
      input.nextLine();

      if (nomor == 0) {
        break;
      }
      if (nomor < 1 || nomor > jumlahMenu) {
        System.out.println("Menu tidak ada. Silakan coba lagi.");
        continue;
      }
      System.out.print("Jumlah : ");
      int jumlah = input.nextInt();
      input.nextLine();
      pesanan[totalPesanan] = daftarMenu[nomor - 1];
      jumlahPesanan[totalPesanan] = jumlah;
      totalPesanan++;
    }
    if (totalPesanan > 0) {
      cetakStruk();
    }
  }

  static void cetakStruk(){
    int total = 0;
    int diskon = 0;
    int gratis = 0;
    System.out.println("\n===== STRUK PEMESANAN =====");
    for (int i = 0; i < totalPesanan; i++) {
      int subtotal = pesanan[i].harga * jumlahPesanan[i];
      System.out.println(pesanan[i].nama + " x " + jumlahPesanan[i] + " = Rp " + subtotal);
      total += subtotal;
    }
    if (total >= 100000) {
      diskon = (int) (total * 0.1);
    }
    if (total >= 50000) {
      for(
        int i = 0; i < totalPesanan; i++
      ){
        if (pesanan[i].kategori.equalsIgnoreCase("Minuman")) {
          gratis += pesanan[i].harga * jumlahPesanan[i];
        }
      }
    }

    int pajak = (int) (total * 0.1);
    int pelayanan = 20000;
    int totalBayar = total + pajak + pelayanan - diskon - gratis;

    System.out.println("-------------------------------");
    System.out.println("Total : Rp." + total);
    System.out.println("Pajak (10%) : Rp." + pajak);
    System.out.println("Biaya Pelayanan : Rp." + pelayanan);
    
    if (diskon > 0) {
      System.out.println("Diskon (10%) : Rp." + diskon);
    }

    if (gratis > 0) {
      System.out.println("Gratis Minuman : Rp." + gratis);
    }

    System.out.println("--------------------------------");
    System.out.println("Total Bayar : Rp." + totalBayar);
  }

  static void kelolaMenu(){
    int pilih;
    do {
      System.out.println("\n===== KELOLA MENU =====");
      System.out.println("1. Tambah Menu");
      System.out.println("2. Ubah Harga");
      System.out.println("3. Hapus Menu");
      System.out.println("0. Kembali");
      System.out.print("Pilih : ");

      pilih = input.nextInt();
      input.nextLine();
      switch (pilih) {
        case 1:
          tambahMenu();
          break;
        case 2:
          ubahHarga();
          break;
        case 3:
          hapusMenu();
          break;
      }
    }
    while (pilih != 0);
  }

  static void tambahMenu() {
    System.out.print("Berapa menu yang ingin ditambahkan? ");
    int jumlah = input.nextInt();
    input.nextLine();
    for(int i = 0; i < jumlah; i++){
      System.out.print("Nama : ");
      String nama = input.nextLine();
      System.out.print("Harga : ");
      int harga = input.nextInt();
      input.nextLine();
      String kategori;
      while(true){
        System.out.print("Kategori (Makanan/Minuman) : ");
        kategori = input.nextLine();
        if (kategori.equalsIgnoreCase("Makanan") || kategori.equalsIgnoreCase("Minuman")) {
          break;
        }
        System.out.println("Kategori tidak valid. Silakan coba lagi.");
      }
      tambahData(nama, harga, kategori);
    }
  }

  static void ubahHarga(){
    tampilSemua();
    System.out.print("Pilih nomor menu yang ingin diubah harganya : ");
    int nomor = input.nextInt();
    input.nextLine();
    System.out.print("Yakin? (Ya/Tidak) : ");
    String konfirmasi = input.nextLine();
    if (konfirmasi.equalsIgnoreCase("Ya")
    ){
      System.out.print("Harga baru : ");
      int harga = input.nextInt();
      daftarMenu[nomor - 1].harga = harga;
    }
  }

  static void hapusMenu(){
    tampilSemua();
    System.out.print("Pilih nomor menu yang ingin dihapus : ");
    int nomor = input.nextInt();
    input.nextLine();
    System.out.print("Yakin? (Ya/Tidak) : ");
    String konfirmasi = input.nextLine();
    if (konfirmasi.equalsIgnoreCase("Ya")) {
      for (int i = nomor - 1; i < jumlahMenu - 1; i++) {
        daftarMenu[i] = daftarMenu[i + 1];
      }
      daftarMenu[--jumlahMenu] = null;
      System.out.println("Menu berhasil dihapus.");
    }
  }

  static void tampilSemua(){
    System.out.println("\n===== MENU =====");
    for(int i = 0; i < jumlahMenu; i++){
      System.out.println((i + 1) + ". " + daftarMenu[i].nama 
      + " | " + daftarMenu[i].kategori 
      + " | Rp " + daftarMenu[i].harga);
    }
  }
}
