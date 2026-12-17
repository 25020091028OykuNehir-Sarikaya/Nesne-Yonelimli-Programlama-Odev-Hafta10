package kutuphane;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Yapılan her işlemin (başarılı ya da başarısız) kaydı. Günün raporu bunlardan üretilir. */
public class IslemKaydi {
    private static final DateTimeFormatter SAAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private LocalDateTime zaman;
    private String tur;        
    private Kitap kitap;       
    private Ogrenci ogrenci;   
    private String hata;       

    public IslemKaydi(String tur, Kitap kitap, Ogrenci ogrenci, String hata) {
        this.zaman = LocalDateTime.now();
        this.tur = tur;
        this.kitap = kitap;
        this.ogrenci = ogrenci;
        this.hata = hata;
    }

    public LocalDateTime getZaman() { return zaman; }
    public String getTur() { return tur; }
    public boolean isBasarili() { return hata == null; }

    public String kitapEtiketi() {
        return kitap == null ? "-" : kitap.getKod() + " - " + kitap.getAd();
    }

    public String ogrenciAdi() {
        return ogrenci == null ? "-" : ogrenci.getAdSoyad();
    }

    
    public String metin() {
        return zaman.format(SAAT) + " | " + tur + " | " + kitapEtiketi() + " | " + ogrenciAdi()
                + " | " + (isBasarili() ? "YAPILDI | Başarılı" : "YAPILMADI | " + hata);
    }
}