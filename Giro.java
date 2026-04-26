public class Giro extends  Rekening{
    double limitPenarikan;

    public Giro(String nama, String noRek, double saldo, double limit){
        super(nama, noRek, saldo);
        this.limitPenarikan = limit;
    }
    @Override
    public void tarik(double jumlah){
        if (jumlah <= saldo + limitPenarikan) {
            saldo -= jumlah;
            System.out.println("Tarik Giro: "+jumlah);
        }else{
            System.out.println("Melebihi limit giro!");
        }
    }
}
