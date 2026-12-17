package kutuphane;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class GunlukRapor {
    private OduncServisi servis;
    private List<IslemKaydi> bugunku;

    public GunlukRapor(OduncServisi servis) {
        this.servis = servis;
        this.bugunku = servis.bugunkuIslemler();
    }

    public String olustur() throws IOException {
        String dosya = "gunun_raporu_" + LocalDate.now() + ".txt";
        try (PrintWriter w = yazici(dosya)) { yaz(w); }
        return new File(dosya).getAbsolutePath();
    }

   
    public String metin() {
        StringWriter sw = new StringWriter();
        PrintWriter w = new PrintWriter(sw);
        yaz(w);
        w.flush();
        return sw.toString();
    }

    private PrintWriter yazici(String dosya) throws IOException {
        return new PrintWriter(new OutputStreamWriter(new FileOutputStream(dosya), StandardCharsets.UTF_8));
    }

    private void yaz(PrintWriter w) {
        ustKisim(w);
        ortaKisim(w);
        altKisim(w);
    }

    private void ustKisim(PrintWriter w) {
        baslik(w);
        ozet(w);
    }

    private void ortaKisim(PrintWriter w) {
        oduncBolumu(w);
        iadeBolumu(w);
        hataBolumu(w);
    }

    private void altKisim(PrintWriter w) {
        tumIslemler(w);
        genelDurum(w);
    }

    private void baslik(PrintWriter w) {
        w.println("==================================================");
        w.println("   KÜTÜPHANE GÜNÜN RAPORU - " + LocalDate.now());
        w.println("==================================================");
        w.println();
    }

    private void ozet(PrintWriter w) {
        long basarili = bugunku.stream().filter(IslemKaydi::isBasarili).count();
        w.println("Toplam işlenen kayıt : " + bugunku.size());
        w.println("Başarılı işlem       : " + basarili);
        w.println("Başarısız işlem      : " + (bugunku.size() - basarili));
        w.println();
    }

    private void oduncBolumu(PrintWriter w) {
        w.println("--- BUGÜN ÖDÜNÇ VERİLEN KİTAPLAR ---");
        Map<String, List<String>> harita = kitapOgrenciHaritasi();
        if (harita.isEmpty()) w.println("Bugün ödünç verilen kitap yok.");
        harita.forEach((kitap, ogr) -> w.println(kitap + " -> " + ogr.size() + " öğrenci aldı: " + ogr));
        w.println();
    }

    
    private Map<String, List<String>> kitapOgrenciHaritasi() {
        Map<String, List<String>> harita = new LinkedHashMap<>();
        for (IslemKaydi i : filtre("ÖDÜNÇ"))
            harita.computeIfAbsent(i.kitapEtiketi(), x -> new ArrayList<>()).add(i.ogrenciAdi());
        return harita;
    }

    private void iadeBolumu(PrintWriter w) {
        w.println("--- BUGÜN İADE ALINAN KİTAPLAR ---");
        List<IslemKaydi> liste = filtre("İADE");
        if (liste.isEmpty()) w.println("Bugün iade alınan kitap yok.");
        liste.forEach(i -> w.println(i.kitapEtiketi() + " <- " + i.ogrenciAdi()));
        w.println();
    }

    private void hataBolumu(PrintWriter w) {
        w.println("--- YAPILAMAYAN İŞLEMLER ---");
        List<IslemKaydi> liste = bugunku.stream().filter(i -> !i.isBasarili()).collect(Collectors.toList());
        if (liste.isEmpty()) w.println("Başarısız işlem yok.");
        liste.forEach(i -> w.println(i.metin()));
        w.println();
    }

    private void tumIslemler(PrintWriter w) {
        w.println("--- TÜM İŞLEMLER ---");
        if (bugunku.isEmpty()) w.println("Bugün işlem yapılmadı.");
        bugunku.forEach(i -> w.println(i.metin()));
        w.println();
    }

    private void genelDurum(PrintWriter w) {
        w.println("--- GENEL DURUM ---");
        w.println("Şu an ödünçte olan kitap : " + servis.aktifOduncler().size());
        w.println("Teslim tarihi geçen kitap: " + servis.gecikenler().size());
        servis.gecikenler().forEach(od -> w.println("   ! " + od.ozet()));
    }

   
    private List<IslemKaydi> filtre(String tur) {
        return bugunku.stream()
                .filter(i -> i.getTur().equals(tur) && i.isBasarili())
                .collect(Collectors.toList());
    }
}