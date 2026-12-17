package kutuphane;

public class Ogrenci {
    private String ogrenciNo;
    private String adSoyad;

    public Ogrenci(String ogrenciNo, String adSoyad) {
        this.ogrenciNo = ogrenciNo;
        this.adSoyad = adSoyad;
    }

    public String getOgrenciNo() { return ogrenciNo; }
    public String getAdSoyad() { return adSoyad; }

    @Override
    public String toString() {
        return ogrenciNo + " - " + adSoyad;
    }
}