public class Kucing extends Hewan {
    private String ras;

    public Kucing(String nama, int umur, String ras) {
        super(nama, umur);
        setRas(ras);
    }

    public void setRas(String ras) {
        if (ras != null && !ras.isBlank()) {
            this.ras = ras;
        } else {
            this.ras = "Campuran";
        }
    }

    public String getRas() {
        return ras;
    }

    @Override
    public void suara() {
        System.out.println("Meong!");
    }

    public void infoKucing() {
        info();
        System.out.println("Ras: " + ras);
    }
}