import java.io.*;
import java.util.Locale;
import java.util.Scanner;

public class B_Surumu {
    static final int KAPASITE = 100;
    static final String DOSYA = "harcamalar.txt";
    static Scanner sc = new Scanner(System.in);
    static String[] aciklamalar = new String[KAPASITE];
    static String[] kategoriler = new String[KAPASITE];
    static double[] tutarlar = new double[KAPASITE];
    static int sayi = 0;
    static double butce = 0;

    public static void main(String[] args) {
        yukle();
        int secim;
        do {
            System.out.println("\n--- HARCAMA TAKİP ---");
            System.out.println("1.Ekle 2.Listele 3.Ara 4.Düzenle 5.Sil 6.Sırala 7.Özet 8.Bütçe 0.Çıkış");
            System.out.print("Seçim: ");
            secim = -1;
            try {
                secim = Integer.parseInt(sc.nextLine().trim());
                switch (secim) {
                    case 1: ekle(); break;
                    case 2: listele(); break;
                    case 3: ara(); break;
                    case 4: duzenle(); break;
                    case 5: sil(); break;
                    case 6: sirala(); break;
                    case 7: ozet(); break;
                    case 8:
                        butce = sayiOku("Bütçe limiti: ");
                        kaydet();
                        break;
                    case 0: System.out.println("Güle güle!"); break;
                    default: System.out.println("Geçersiz seçim.");
                }
            } catch (NumberFormatException e) {
                System.out.println("UYARI: Geçerli ve eksi olmayan bir sayı girin.");
            }
        } while (secim != 0);
    }

    static String metinOku(String soru) {
        System.out.print(soru);
        return sc.nextLine();
    }

    static double sayiOku(String soru) {
        double d = Double.parseDouble(metinOku(soru).trim().replace(',', '.'));
        if (!(d >= 0) || Double.isInfinite(d)) throw new NumberFormatException();
        return d;
    }

    static void ekle() {
        if (sayi >= KAPASITE) {
            System.out.println("UYARI: Kapasite dolu (" + KAPASITE + " kayıt).");
            return;
        }
        String aciklama = metinOku("Açıklama: ");
        String kategori = metinOku("Kategori: ");
        double tutar = sayiOku("Tutar: ");
        aciklamalar[sayi] = aciklama;
        kategoriler[sayi] = kategori;
        tutarlar[sayi] = tutar;
        sayi++;
        kaydet();
        System.out.println("Eklendi.");
    }

    static void yazdir(int i) {
        System.out.println((i + 1) + ". " + aciklamalar[i] + " | " + kategoriler[i] + " | " + tutarlar[i] + " TL");
    }

    static void listele() {
        if (sayi == 0) System.out.println("Kayıt yok.");
        for (int i = 0; i < sayi; i++) yazdir(i);
    }

    static void ara() {
        Locale tr = Locale.forLanguageTag("tr-TR");
        String aranan = metinOku("Aranacak açıklama: ").trim().toLowerCase(tr);
        if (aranan.isEmpty()) {
            System.out.println("UYARI: Arama kelimesi boş olamaz.");
            return;
        }
        boolean bulundu = false;
        for (int i = 0; i < sayi; i++) {
            if (aciklamalar[i].toLowerCase(tr).contains(aranan)) {
                yazdir(i);
                bulundu = true;
            }
        }
        if (!bulundu) System.out.println("Bulunamadı.");
    }

    static void duzenle() {
        listele();
        int i = (int) sayiOku("Kayıt no: ") - 1;
        if (i < 0 || i >= sayi) {
            System.out.println("Geçersiz no.");
            return;
        }
        String aciklama = metinOku("Yeni açıklama: ");
        String kategori = metinOku("Yeni kategori: ");
        double tutar = sayiOku("Yeni tutar: ");
        aciklamalar[i] = aciklama;
        kategoriler[i] = kategori;
        tutarlar[i] = tutar;
        kaydet();
    }

    static void sil() {
        listele();
        int no = (int) sayiOku("Silinecek no: ") - 1;
        if (no < 0 || no >= sayi) {
            System.out.println("Geçersiz no.");
            return;
        }
        for (int i = no; i < sayi - 1; i++) {
            aciklamalar[i] = aciklamalar[i + 1];
            kategoriler[i] = kategoriler[i + 1];
            tutarlar[i] = tutarlar[i + 1];
        }
        sayi--;
        kaydet();
        System.out.println("Silindi.");
    }

    // Tutara göre büyükten küçüğe (bubble sort)
    static void sirala() {
        for (int a = 0; a < sayi - 1; a++) {
            for (int b = 0; b < sayi - 1 - a; b++) {
                if (tutarlar[b] < tutarlar[b + 1]) {
                    double t = tutarlar[b]; tutarlar[b] = tutarlar[b + 1]; tutarlar[b + 1] = t;
                    String s = aciklamalar[b]; aciklamalar[b] = aciklamalar[b + 1]; aciklamalar[b + 1] = s;
                    s = kategoriler[b]; kategoriler[b] = kategoriler[b + 1]; kategoriler[b + 1] = s;
                }
            }
        }
        kaydet();
        listele();
    }

    static void ozet() {
        double toplam = 0;
        for (int i = 0; i < sayi; i++) toplam += tutarlar[i];
        System.out.println("Kayıt sayısı: " + sayi);
        System.out.println("Toplam: " + toplam + " TL");

        // Aynı kategori daha önce yazıldıysa atla, değilse toplamını bul
        Locale tr = Locale.forLanguageTag("tr-TR");
        for (int i = 0; i < sayi; i++) {
            String ad = kategoriler[i].toLowerCase(tr);
            boolean yazildi = false;
            for (int k = 0; k < i; k++) {
                if (kategoriler[k].toLowerCase(tr).equals(ad)) yazildi = true;
            }
            if (yazildi) continue;
            double kategoriToplam = 0;
            for (int k = i; k < sayi; k++) {
                if (kategoriler[k].toLowerCase(tr).equals(ad)) kategoriToplam += tutarlar[k];
            }
            double yuzde = toplam > 0 ? kategoriToplam * 100 / toplam : 0;
            System.out.printf("%s: %.2f TL (%%%.1f)%n", kategoriler[i], kategoriToplam, yuzde);
        }
        if (butce > 0) {
            double oran = toplam * 100 / butce;
            int dolu = (int) Math.min(20, Math.round(oran / 5));
            System.out.printf("Bütçe: [%s%s] %%%.0f%n", "#".repeat(dolu), "-".repeat(20 - dolu), oran);
            System.out.println("Kalan bütçe: " + (butce - toplam) + " TL");
        }
    }

    static void kaydet() {
        try (PrintWriter pw = new PrintWriter(DOSYA, "UTF-8")) {
            pw.println(butce);
            for (int i = 0; i < sayi; i++) {
                pw.println(aciklamalar[i] + ";" + kategoriler[i] + ";" + tutarlar[i]);
            }
        } catch (IOException e) {
            System.out.println("Kaydedilemedi.");
        }
    }

    static void yukle() {
        File f = new File(DOSYA);
        if (!f.exists()) return;
        try (Scanner d = new Scanner(f, "UTF-8")) {
            if (d.hasNextLine()) butce = Double.parseDouble(d.nextLine());
            while (d.hasNextLine() && sayi < KAPASITE) {
                String[] p = d.nextLine().split(";");
                aciklamalar[sayi] = p[0];
                kategoriler[sayi] = p[1];
                tutarlar[sayi] = Double.parseDouble(p[2]);
                sayi++;
            }
        } catch (IOException e) {
            System.out.println("Dosya okunamadı.");
        }
    }
}
