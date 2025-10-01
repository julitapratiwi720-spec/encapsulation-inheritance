public class KucingAnggora extends Kucing {
    private boolean buluPanjang;

    public KucingAnggora(String nama, int umur, boolean buluPanjang) {
        super(nama, umur, "Anggora");
        setBuluPanjang(buluPanjang);
    }

    public void setBuluPanjang(boolean buluPanjang) {
        this.buluPanjang = buluPanjang;
    }

    public boolean isBuluPanjang() {
        return buluPanjang;
    }

    @Override
    public void suara() {
        System.out.println("Meooong~");
    }

    public void grooming() {
        if (buluPanjang) {
            System.out.println(getNama() + " sedang grooming bulu panjang");
        } else {
            System.out.println(getNama() + " tidak perlu grooming intensif");
        }
    }
}