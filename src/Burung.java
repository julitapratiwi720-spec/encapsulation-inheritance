public class Burung extends Hewan {
    private String warna;

    public Burung(String nama, int umur, String warna) {
        super(nama, umur);
        setWarna(warna);
    }

    public void setWarna(String warna) {
        if (warna != null && !warna.isBlank()) {
            this.warna = warna;
        } else {
            this.warna = "Tidak Diketahui";
        }
    }

    public String getWarna() {
        return warna;
    }

    @Override
    public void suara() {
        System.out.println("Cuit cuit!");
    }

    public void infoBurung() {
        info();
        System.out.println("Warna: " + warna);
    }
}