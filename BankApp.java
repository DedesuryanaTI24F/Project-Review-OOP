import java.util.ArrayList;

public class BankApp {
    public static void main(String[] args) {

        Tabungan tab = new Tabungan("Andi", "001", 1000000, 5);
        Giro giro = new Giro("Budi", "002", 500000, 1000000);
        Deposito dep = new Deposito("Citra", "003", 2000000, 6, 6);

        // Transaksi
        tab.setor(200000);
        tab.setor(100000, true);
        tab.tarik(150000);

        giro.tarik(800000);

        System.out.println("Bunga Tabungan: " + tab.hitunganBunga(6));
        System.out.println("Bunga Deposito: " + dep.hitunganBunga());

        dep.tarik(500000);

                // ArrayList
        ArrayList<Rekening> daftar = new ArrayList<>();
        daftar.add(tab);
        daftar.add(giro);
        daftar.add(dep);

        System.out.println("\n=== DATA SEMUA REKENING ===");
        for (Rekening r : daftar) {
            r.tampilkanInfo();
            System.out.println("-------------------");
        }

        // Saldo tertinggi & terendah
        Rekening max = daftar.get(0);
        Rekening min = daftar.get(0);

        for (Rekening r : daftar) {
            if (r.saldo > max.saldo) max = r;
            if (r.saldo < min.saldo) min = r;
        }

        System.out.println("\nSaldo Tertinggi: " + max.namaPemilik + " = " + max.saldo);
        System.out.println("Saldo Terendah: " + min.namaPemilik + " = " + min.saldo);
    }
}

