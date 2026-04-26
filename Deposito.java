public class Deposito extends Rekening {
    int jangkawaktuBulan;
    double sukuBunga;

    public Deposito(String nama, String noRek, double saldo, int waktu, double bunga){
        super(nama, noRek, saldo);
        this.jangkawaktuBulan = waktu;
        this.sukuBunga = bunga;
    }
    public double hitunganBunga(){
        return saldo * (sukuBunga / 100) * jangkawaktuBulan / 12;
    }
    @Override
    public void tarik(double jumlah){
        double denda = saldo * 0.10;
        saldo -= (jumlah + denda);
        System.out.println("Tarik sebeum jatuh tempo , kena dend: "+ denda);
    }
}
