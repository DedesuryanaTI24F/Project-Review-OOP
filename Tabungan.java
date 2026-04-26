public class Tabungan extends Rekening{
    double bungaTahunan;

    public Tabungan(String nama, String noRek, double saldo, double bunga){
        super(nama, noRek, saldo);
        this.bungaTahunan = bunga;
    }
    public double  hitunganBunga(int bulan){
        return saldo * (bungaTahunan / 100) * bulan / 12;
    }
    @Override
    public void tampilkanInfo(){
        super.tampilkanInfo();
        System.out.println("Bunga Tahunan: "+ bungaTahunan + "%");
    }
}
