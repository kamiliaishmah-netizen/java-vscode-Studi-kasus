import java.util.ArrayList;
import java.util.Scanner;

class Item {
    private String nama;
    private int jumlahBarang;
    private int hargaSatuan;

    public Item(String nama, int jumlahBarang, int hargaSatuan) {
        this.nama = nama;
        this.jumlahBarang = jumlahBarang;
        this.hargaSatuan = hargaSatuan;
    }

    public String getNama() {
        return nama;
    }

    public int getJumlah() {
        return jumlahBarang;
    }

    public int getHargaSatuan() {
        return hargaSatuan;
    }

    public int getTotalHarga() {
        return jumlahBarang * hargaSatuan;
    }
}

class Transaksi {
    private ArrayList<Item> daftarItem = new ArrayList<>();

    public void tambahItem(Item item) {
        daftarItem.add(item);
    }

    public int hitungTotalBelanja() {
        int total = 0;
        for (Item i : daftarItem) {
            total += i.getTotalHarga();
        }
        return total;
    }

    public void cetakStruk() {
        System.out.println("========= STRUK FILKOMMART =========");
        for (Item i : daftarItem) {
            System.out.println(i.getNama() + " (" + i.getJumlah() + " x " + i.getHargaSatuan() + ") = " + i.getTotalHarga());
        }
        System.out.println("------------------------------------");
        System.out.println("Total Belanja = " + hitungTotalBelanja());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Transaksi trx = new Transaksi();

        System.out.print("Jumlah barang yang dibeli: ");
        int n = in.nextInt();
        in.nextLine(); 

        for (int i = 0; i < n; i++) {
            System.out.println("Barang ke-" + (i + 1));

            System.out.print("Nama barang: ");
            String nama = in.nextLine();

            System.out.print("Jumlah satuan: ");
            int jumlah = in.nextInt();

            System.out.print("Harga satuan: ");
            int harga = in.nextInt();
            in.nextLine();

            Item item = new Item(nama, jumlah, harga);
            trx.tambahItem(item);
        }

        trx.cetakStruk();
    }
}