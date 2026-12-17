package kutuphane;

public class Kitap {
    private String kod;
    private String ad;
    private String kategori;
    private boolean oduncte;

    public Kitap(String kod, String ad, String kategori) {
        this.kod = kod;
        this.ad = ad;
        this.kategori = kategori;
        this.oduncte = false;
    }

    public String getKod() { return kod; }
    public String getAd() { return ad; }
    public String getKategori() { return kategori; }
    public boolean isOduncte() { return oduncte; }
    public void setOduncte(boolean oduncte) { this.oduncte = oduncte; }

    public String durum() {
        return oduncte ? "Ödünçte" : "Rafta";
    }

    /** Arama metni ad, kod veya kategoriden birinde geçiyor mu? */
    public boolean eslesir(String metin) {
        String m = metin.toLowerCase().trim();
        return ad.toLowerCase().contains(m) || kod.toLowerCase().contains(m)
                || kategori.toLowerCase().contains(m);
    }

    /** Tablo satırı: kod, ad, kategori, durum. */
    public Object[] satir() {
        return new Object[]{kod, ad, kategori, durum()};
    }

    public String bilgi() {
        return "Kitap     : " + ad + "\nKategori  : " + kategori + "\nDurum     : " + durum();
    }

    @Override
    public String toString() {
        return kod + " - " + ad + " (" + kategori + ")";
    }
}