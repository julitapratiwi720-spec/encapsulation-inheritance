public class Anjing extends Hewan {
    private String jenis;

    public Anjing(String nama, int umur, String jenis) {
        super(nama, umur);
        setJenis(jenis);
    }

    public void setJenis(String jenis) {
        if (jenis != null && !jenis.isBlank()) {
            this.jenis = jenis;
        } else {
            this.jenis = "Tidak Diketahui";
        }
    }

    public String getJenis() {
        return jenis;
    }

    @Override
    public void suara() {
        System.out.println("Guk guk!");
    }

    public void infoAnjing() {
        info();
        System.out.println("Jenis: " + jenis);
    }
}