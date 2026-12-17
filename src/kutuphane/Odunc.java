package kutuphane;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class Odunc {
    public static final int MAX_GUN = 30;

    private Kitap kitap;
    private Ogrenci ogrenci;
    private LocalDate alisTarihi;
    private LocalDate sonTeslimTarihi;
    private LocalDate iadeTarihi;   

    public Odunc(Kitap kitap, Ogrenci ogrenci, int gun) {
        this.kitap = kitap;
        this.ogrenci = ogrenci;
        this.alisTarihi = LocalDate.now();
        this.sonTeslimTarihi = alisTarihi.plusDays(gun);
    }

    public Kitap getKitap() { return kitap; }
    public Ogrenci getOgrenci() { return ogrenci; }
    public LocalDate getAlisTarihi() { return alisTarihi; }
    public LocalDate getSonTeslimTarihi() { return sonTeslimTarihi; }
    public LocalDate getIadeTarihi() { return iadeTarihi; }

    public boolean aktifMi() { return iadeTarihi == null; }

    public void iadeEt() { this.iadeTarihi = LocalDate.now(); }

    /** Kalan gün (negatifse gecikme var). */
    public long kalanGun() {
        return ChronoUnit.DAYS.between(LocalDate.now(), sonTeslimTarihi);
    }

    public boolean gecikmisMi() { return aktifMi() && kalanGun() < 0; }

    public boolean ogrenciMi(String ogrenciNo) {
        return ogrenci.getOgrenciNo().equals(ogrenciNo);
    }

   
    public Object[] satir() {
        return new Object[]{kitap.getKod(), kitap.getAd(), alisTarihi, sonTeslimTarihi, kalanGun()};
    }

    
    public String bilgi() {
        return "\nÖğrenci   : " + ogrenci.getAdSoyad() + "\nSon teslim: "
                + sonTeslimTarihi + " (" + kalanGun() + " gün kaldı)";
    }

    public String ozet() {
        return kitap.getAd() + " - " + ogrenci.getAdSoyad() + " (son teslim: " + sonTeslimTarihi + ")";
    }
}