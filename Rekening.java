public class Rekening{
    String namaPemilik;
    String nomorRekening;
    double saldo;

    public Rekening(String nama, String noRek, double saldo){
        this.namaPemilik = nama;
        this.nomorRekening = noRek;
        this.saldo = saldo;
    }

    public void setor(double jumlah){
        saldo += jumlah;
        System.out.println("Setor tunai: "+ jumlah);
    }
    public void setor(double jumlah, boolean transfer){
        if (transfer) {
            saldo += (jumlah - 2500);
            System.out.println("Setor transfer: "+ jumlah + "(biaya admin 2500)");
        }else{
            setor(jumlah);
        }
    }
    public void tarik(double jumlah){
        if (jumlah <= saldo) {
            saldo -= jumlah;
            System.out.println("Tarik: "+jumlah);
        }else{
            System.out.println("Saldo tidak cukup!");
        }
    }
    public void tampilkanInfo(){
        System.out.println("Nama: "+ namaPemilik);
        System.out.println("no rek: "+ nomorRekening);
        System.out.println("Saldo: "+saldo);
    }
}