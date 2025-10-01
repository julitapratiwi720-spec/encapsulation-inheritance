public abstract class Hewan {
    private String nama;
    private int umur;

    public Hewan(String nama, int umur) {
        setNama(nama);
        setUmur(umur);
    }

    // Setter & Getter
    public void setNama(String nama) {
        if (nama != null && !nama.isBlank()) {
            this.nama = nama;
        } else {
            this.nama = "Tidak Diketahui";
        }
    }

    public String getNama() {
        return nama;
    }

    public void setUmur(int umur) {
        if (umur > 0) {
            this.umur = umur;
        } else {
            this.umur = 1;
        }
    }

    public int getUmur() {
        return umur;
    }

    public abstract void suara();

    public void info() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
    }
}