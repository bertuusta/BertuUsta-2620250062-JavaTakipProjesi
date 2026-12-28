# Kişisel Harcama / Bütçe Takip Uygulaması

- **Ad Soyad:** Bertu Usta
- **Öğrenci No:** 2620250062
- **Ders:** Programlama Temelleri ve Algoritma — Bireysel Final Projesi

Sunum dosyası: [sunum/BertuUsta_Harcama_Takip_Sunum.pdf](sunum/BertuUsta_Harcama_Takip_Sunum.pdf)

## 1. Proje Özeti ve Konu Tanımı

- **Uygulamanın amacı:** Kişisel harcamaları kaydedip bütçeyi takip etmek.
- **Kayıt alanları:** açıklama, kategori, tutar (TL).
- **Arama ölçütü:** harcama açıklaması.
- **Veri yapısı:** standart Java dizileri (paralel diziler) ve `kayitSayisi` sayacı.
- **Kapasite:** A sürümü 50, B sürümü 100 kayıt.

## 2. Derleme ve Çalıştırma Adımları

Komutlar deponun ana klasöründen çalıştırılır.

### A Sürümü (kendi uygulamam), ana sınıf: `A_Surumu`

```bash
cd A_Surumu
javac -encoding UTF-8 A_Surumu.java
java A_Surumu
```

### B Sürümü (yapay zekâ), ana sınıf: `B_Surumu`

```bash
cd B_Surumu
javac -encoding UTF-8 B_Surumu.java
java B_Surumu
```

## 3. Akış Şeması (A Sürümü)

### Ana menü

![Ana menü akış şeması](gorseller/akis_semasi.png)

### Ekleme, listeleme ve arama

![İşlemlerin akış şeması](gorseller/akis_semasi_devami.png)

## 4. A Sürümü — Kod Açıklaması

**Seçilen işlem:** Kayıt arama

```java
System.out.print("Aranacak harcama açıklaması: ");
String aranan = sc.nextLine().trim();
java.util.Locale tr = java.util.Locale.forLanguageTag("tr-TR");
String arananKucuk = aranan.toLowerCase(tr);
boolean bulundu = false;

for (int i = 0; i < kayitSayisi; i++) {
    if (!aranan.isEmpty() && aciklamalar[i].toLowerCase(tr).contains(arananKucuk)) {
        System.out.printf("Bulundu -> %d. %s | %s | %.2f TL%n",
                (i + 1), aciklamalar[i], kategoriler[i], tutarlar[i]);
        bulundu = true;
    }
}

if (!bulundu) {
    System.out.println("\"" + aranan + "\" ile eşleşen harcama bulunamadı.");
}
```

- **Girdinin alınması:** Aranan metin `sc.nextLine()` ile okunur, `trim()` ile baştaki ve sondaki boşluklar silinir.
- **Karar yapısı:** `if` boş aramayı eler ve açıklamanın aranan metni içerip içermediğine bakar. Bu koddan önce, kayıt yoksa arama yapılmaz.
- **Döngü ve dizi:** `for` döngüsü yalnızca dolu indeksleri (`0` ile `kayitSayisi - 1` arası) gezer. Aynı indeks üç dizide de aynı harcamayı gösterir.
- **Çıktı:** Eşleşen her kayıt `printf` ile yazdırılır. Hiç eşleşme yoksa `bulundu` bayrağı sayesinde mesaj bir kez gösterilir.

## 5. B Sürümü — Yapay Zekâ Prompt Günlüğü

**Kullanılan yapay zekâ aracı:** Claude (Claude Sonnet 5.6)

Görseller, programların gerçek konsol çıktısından oluşturulmuştur.

### Prompt 1 — İlk sürüm

> Java'da ArrayList ve veritabanı kullanmadan, normal dizilerle konsoldan çalışan bir harcama takip programı yapalım. Ekleme, listeleme, arama, düzenleme, silme, sıralama, özet ve bütçe limiti olsun. Verileri txt dosyasına kaydedip açılışta geri okusun

- **Amaç:** Temel işlemleri olan ilk sürümü üretmek.
- **Sonuç ve gözlem:** Sürüm derlendi. Menüye harf yazınca program kapandı, arama yalnızca birebir eşleşmeyi buldu.

### Prompt 2 — Hata düzeltme

> Derlerken cannot find symbol hatası alıyorum (kayitSayisi yerine yanlışlıkla kayitSayi yazmışım gibi görünüyor). Ayrıca menüye harf yazınca, dizi dolunca (100 kayıt) veya tutara eksi sayı girince program kapanıyor. Buraları düzeltip uyarı vererek menüye dönmesini sağlar mısın

- **Amaç:** Hatalı girdilerde programın kapanmasını önlemek.
- **Sonuç:** Harf ve eksi tutar girildiğinde uyarı verip menüye dönüyor, 100 kayıtta kapasite uyarısı veriyor. Bu süreçte "cannot find symbol" hatası görülmedi.

**Öncesi / sonrası (girdi: `abc`):**

![Prompt 2 öncesi](gorseller/prompt2_once.png)

![Prompt 2 sonrası](gorseller/prompt2_sonra.png)

### Prompt 3 — Özellik iyileştirme

> Arama büyük/küçük harf duyarsız ve kısmi eşleşmeli olsun (Türkçe karakter uyumlu). Özete kategori yüzdesi ve bütçe çubuğu ekle. Denemek için birkaç örnek girdi ve çıktı da yaz

- **Amaç:** Aramayı ve özet ekranını geliştirmek.
- **Sonuç:** Arama kısmi ve harf duyarsız oldu, özete kategori yüzdesi ve bütçe çubuğu eklendi (çubuk, bütçe limiti girilince görünür).

**Öncesi / sonrası (girdi: `1`, Ekmek, Market, `25.50`, `3`, `EKM`, `7`):**

![Prompt 3 öncesi](gorseller/prompt3_once.png)

![Prompt 3 sonrası](gorseller/prompt3_sonra.png)

## 6. Test Tablosu ve Karşılaştırma

Her iki sürüm boş listeyle (`harcamalar.txt` olmadan) başlatıldı ve aynı girdiler aynı sırayla verildi.

| # | Test senaryosu | Girdi | Beklenen sonuç | A Sürümü | B Sürümü |
|---|---|---|---|---|---|
| 1 | Kayıt eklemeden listeleme | `2` | Kayıt yok mesajı | Geçti: "Henüz kayıtlı harcama yok." | Geçti: "Kayıt yok." |
| 2 | Zorunlu alanı boş bırakma | `1`, Enter | Uyarı, kayıt eklenmez | Geçti: uyarı verip tekrar sorar | **Kaldı:** boş kayıt ekleniyor |
| 3 | Geçerli kayıt ekleme ve listeleme | Ekmek, Market, `25,50`, sonra `2` | Kayıt listede görünür | Geçti: toplam 25.50 TL | Geçti: toplam `7` özetinde görünür |
| 4 | Olan ve olmayan kaydı arama | `3` ekmek, `3` yok | Bulundu / bulunamadı | Geçti | Geçti |
| 5 | Geçersiz menü girdisi | `9`, `abc` | Uyarı, yeniden seçim | Geçti | Geçti |
| 6 | Dizi doluyken ekleme | 50 / 100 kayıttan sonra `1` | Kapasite uyarısı | Geçti: 51. kayıt reddedildi | Geçti: 101. kayıt reddedildi |
| 7 | İşlemden dönme ve çıkış | A: `4`, B: `0` | Menüye dönüş, program kapanır | Geçti | Geçti |

### Somut Farklar

1. **Girdi kontrolü:** A sürümü boş alanı ve geçersiz tutarı aynı yerde tekrar sorar. B sürümü geçersiz tutarda `try-catch` ile uyarıp menüye döner, boş alanı ise kontrol etmez.
2. **Yapı:** A sürümü tek `main` metodu içindedir, B sürümü işlemleri ayrı metotlara böler.
3. **Veri saklama:** A sürümü verileri yalnız bellekte tutar, B sürümü `harcamalar.txt` dosyasına da kaydeder.
4. **Dizi yönetimi:** A sürümünde kapasite 50, B sürümünde 100 kayıttır. B sürümü silmede kayıtları kaydırır.

### Tercih ve Gerekçe

A sürümünü tercih ediyorum: daha kısa ve anlaşılır, her satırını açıklayabiliyorum. B sürümü daha çok özellik sunuyor ve metotlara bölünmüş yapısı büyük projelerde daha düzenli.
