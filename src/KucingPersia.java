public class KucingPersia extends Kucing {
    private boolean buluPendek;

    public KucingPersia(String nama, int umur, boolean buluPendek) {
        super(nama, umur, "Persia");
        setBuluPendek(buluPendek);
    }

    public void setBuluPendek(boolean buluPendek) {
        this.buluPendek = buluPendek;
    }

    public boolean isBuluPendek() {
        return buluPendek;
    }

    @Override
    public void suara() {
        System.out.println("Meeeooong!");
    }

    public void grooming() {
        if (buluPendek) {
            System.out.println(getNama() + " grooming ringan karena bulu pendek");
        } else {
            System.out.println(getNama() + " grooming intensif karena bulu lebat");
        }
    }
}