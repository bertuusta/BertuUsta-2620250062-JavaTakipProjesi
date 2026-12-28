import java.util.Scanner;

/**
 * Kişisel Harcama / Bütçe Takip Uygulaması - (kendi yazdığım sürüm)
 */
public class A_Surumu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int KAPASITE = 50;                       // en fazla 50 harcama kaydı
        String[] aciklamalar = new String[KAPASITE];   // harcamanın açıklaması (arama alanı)
        String[] kategoriler = new String[KAPASITE];   // kategori (Market, Fatura, Ulaşım...)
        double[] tutarlar = new double[KAPASITE];      // harcama tutarı (TL)
        int kayitSayisi = 0;                           // dizide kaç kayıt var, sonraki boş indeks de budur

        int secim;

        do {
            // ---- ANA MENÜ ----
            System.out.println();
            System.out.println("===== HARCAMA TAKİP UYGULAMASI =====");
            System.out.println("1. Harcama Ekle");
            System.out.println("2. Harcamaları Listele");
            System.out.println("3. Harcama Ara (açıklamaya göre)");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminiz: ");

            // Menü girdisi sayı mı? Değilse çökmeden uyarı ver.
            if (sc.hasNextInt()) {
                secim = sc.nextInt();
                sc.nextLine();          // nextInt() sonrası satır sonu bellek kısmından temizle
            } else {
                sc.nextLine();          // hatalı girdiyi (harf veya sembol) ise bellekten at
                secim = -1;
            }

            switch (secim) {

                case 1: // ---- HARCAMA EKLE ----
                    if (kayitSayisi >= KAPASITE) {
                        // Dizi doluysa yeni kayıt alınmayacaktır.
                        System.out.println("UYARI: Kapasite dolu! En fazla " + KAPASITE + " kayıt eklenebilir.");
                    } else {
                        // Açıklama: boş olamaz, geçerli olana kadar tekrar sor
                        String aciklama = "";
                        while (aciklama.isEmpty()) {
                            System.out.print("Harcama açıklaması: ");
                            aciklama = sc.nextLine().trim();
                            if (aciklama.isEmpty()) {
                                System.out.println("UYARI: Açıklama boş bırakılamaz!");
                            }
                        }

                        // Kategori: boş olamaz
                        String kategori = "";
                        while (kategori.isEmpty()) {
                            System.out.print("Kategori: ");
                            kategori = sc.nextLine().trim();
                            if (kategori.isEmpty()) {
                                System.out.println("UYARI: Kategori boş bırakılamaz!");
                            }
                        }

                        // Tutar: sayı olmalı ve 0'dan büyük olmalı
                        double tutar = 0;
                        boolean tutarGecerli = false;
                        while (!tutarGecerli) {
                            System.out.print("Tutar (TL): ");
                            String giris = sc.nextLine().trim().replace(',', '.'); // 12,50 -> 12.50
                            try {
                                tutar = Double.parseDouble(giris);
                                if (tutar > 0) {
                                    tutarGecerli = true;
                                } else {
                                    System.out.println("UYARI: Tutar 0'dan büyük olmalı!");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("UYARI: Lütfen geçerli bir sayı girin!");
                            }
                        }

                        // Geçerli kayıt, kayitSayisi indeksine yazılır; sonra sayaç artar
                        aciklamalar[kayitSayisi] = aciklama;
                        kategoriler[kayitSayisi] = kategori;
                        tutarlar[kayitSayisi] = tutar;
                        kayitSayisi++;
                        System.out.println("Harcama eklendi. (Toplam kayıt: " + kayitSayisi + "/" + KAPASITE + ")");
                    }
                    break;

                case 2: // ---- LİSTELE ----
                    if (kayitSayisi == 0) {
                        System.out.println("Henüz kayıtlı harcama yok.");
                    } else {
                        double toplam = 0;
                        System.out.println("\n--- HARCAMA LİSTESİ ---");
                        for (int i = 0; i < kayitSayisi; i++) {
                            System.out.printf("%d. %s | %s | %.2f TL%n",
                                    (i + 1), aciklamalar[i], kategoriler[i], tutarlar[i]);
                            toplam += tutarlar[i];
                        }
                        System.out.printf("TOPLAM HARCAMA: %.2f TL%n", toplam);
                    }
                    break;

                case 3: // ---- ARA ----
                    if (kayitSayisi == 0) {
                        System.out.println("Aranacak kayıt yok, önce harcama ekleyin.");
                    } else {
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
                    }
                    break;

                case 4: // ---- ÇIKIŞ ----
                    System.out.println("Güle güle! Programdan çıkılıyor...");
                    break;

                default: // 1-4 dışındaki sayı ya da harf
                    System.out.println("UYARI: Geçersiz seçim! Lütfen 1-4 arasında bir sayı girin.");
            }

        } while (secim != 4);   // çıkış seçilene kadar menü tekrarlanır

        sc.close();
    }
}
