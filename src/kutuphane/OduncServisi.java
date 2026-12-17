package kutuphane;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class OduncServisi {
    private List<Kitap> kitaplar = new ArrayList<>();
    private List<Ogrenci> ogrenciler = new ArrayList<>();
    private List<Odunc> oduncler = new ArrayList<>();
    private List<IslemKaydi> islemler = new ArrayList<>();

    
    public void kitapEkle(Kitap k) { kitaplar.add(k); }
    public void ogrenciEkle(Ogrenci o) { ogrenciler.add(o); }
    public List<Kitap> getKitaplar() { return kitaplar; }
    public List<Ogrenci> getOgrenciler() { return ogrenciler; }
    public List<Odunc> getOduncler() { return oduncler; }

    public Kitap kitapBul(String kod) {
        for (Kitap k : kitaplar)
            if (k.getKod().equalsIgnoreCase(kod)) return k;
        return null;
    }

    public Ogrenci ogrenciBul(String no) {
        for (Ogrenci o : ogrenciler)
            if (o.getOgrenciNo().equals(no)) return o;
        return null;
    }

   
    public List<Kitap> kitapAra(String metin) {
        List<Kitap> sonuc = new ArrayList<>();
        for (Kitap k : kitaplar)
            if (k.eslesir(metin)) sonuc.add(k);
        return sonuc;
    }

    
    public String oduncVer(String kitapKodu, String ogrenciNo, int gun) {
        Kitap k = kitapBul(kitapKodu);
        Ogrenci o = ogrenciBul(ogrenciNo);
        String hata = oduncHatasi(k, o, gun);
        if (hata == null) oduncKaydet(k, o, gun);
        return kayitEt("ÖDÜNÇ", k, o, hata);
    }

    private String oduncHatasi(Kitap k, Ogrenci o, int gun) {
        if (k == null) return "Kitap bulunamadı.";
        if (o == null) return "Öğrenci bulunamadı.";
        if (k.isOduncte()) return "Bu kitap şu an başka bir öğrencide.";
        return (gun < 1 || gun > Odunc.MAX_GUN) ? "Süre 1-" + Odunc.MAX_GUN + " gün olmalı." : null;
    }

    private void oduncKaydet(Kitap k, Ogrenci o, int gun) {
        oduncler.add(new Odunc(k, o, gun));
        k.setOduncte(true);
    }

    // ---------- İade alma ----------
    public String iadeAl(String kitapKodu) {
        Kitap k = kitapBul(kitapKodu);
        Odunc od = kitabinAktifOdunc(kitapKodu);
        String hata = iadeHatasi(k, od);
        if (hata == null) iadeKaydet(od);
        return kayitEt("İADE", k, od == null ? null : od.getOgrenci(), hata);
    }

    private String iadeHatasi(Kitap k, Odunc od) {
        if (k == null) return "Kitap bulunamadı.";
        return od == null ? "Bu kitap zaten kütüphanede." : null;
    }

    private void iadeKaydet(Odunc od) {
        od.iadeEt();
        od.getKitap().setOduncte(false);
    }

    private String kayitEt(String tur, Kitap k, Ogrenci o, String hata) {
        islemler.add(new IslemKaydi(tur, k, o, hata));
        return hata;
    }

    // ---------- Sorgular ----------
    public List<Odunc> ogrencininKitaplari(String ogrenciNo) {
        List<Odunc> liste = new ArrayList<>();
        for (Odunc od : oduncler)
            if (od.aktifMi() && od.ogrenciMi(ogrenciNo)) liste.add(od);
        return liste;
    }

    
    public Odunc kitabinAktifOdunc(String kitapKodu) {
        for (Odunc od : oduncler)
            if (od.aktifMi() && od.getKitap().getKod().equalsIgnoreCase(kitapKodu)) return od;
        return null;
    }

    public List<Odunc> aktifOduncler() {
        return oduncler.stream().filter(Odunc::aktifMi).collect(Collectors.toList());
    }

    public List<Odunc> gecikenler() {
        return oduncler.stream().filter(Odunc::gecikmisMi).collect(Collectors.toList());
    }

    public List<IslemKaydi> bugunkuIslemler() {
        return islemler.stream()
                .filter(i -> i.getZaman().toLocalDate().equals(LocalDate.now()))
                .collect(Collectors.toList());
    }

   
    public Object[][] kitapTablosu(String metin) {
        List<Kitap> sonuc = kitapAra(metin);
        Object[][] tablo = new Object[sonuc.size()][];
        for (int i = 0; i < sonuc.size(); i++) tablo[i] = sonuc.get(i).satir();
        return tablo;
    }

    public String kitapBilgisi(String kod) {
        Kitap k = kitapBul(kod);
        if (k == null) return "Kitap bulunamadı.";
        Odunc od = kitabinAktifOdunc(kod);
        return k.bilgi() + (od == null ? "" : od.bilgi());
    }

    public Object[][] ogrenciTablosu(String ogrenciNo) {
        List<Odunc> liste = ogrencininKitaplari(ogrenciNo);
        Object[][] tablo = new Object[liste.size()][];
        for (int i = 0; i < liste.size(); i++) tablo[i] = liste.get(i).satir();
        return tablo;
    }

    public String ogrenciAdi(String no) {
        Ogrenci o = ogrenciBul(no);
        return o == null ? "Öğrenci bulunamadı." : o.getAdSoyad();
    }

   
    public String gunRaporuMetni() {
        return new GunlukRapor(this).metin();
    }

    
    public String gunRaporuOlustur() throws IOException {
        return new GunlukRapor(this).olustur();
    }
}