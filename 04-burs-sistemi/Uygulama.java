import java.util.Scanner;

public class Uygulama {

    // ---------------------------------------------------------------
    // KT3: GİRDİ DOĞRULAMA METODU
    // min ile max arasında bir değer girilene kadar yeniden sorar.
    // (KT2'deki üç ayrı do-while döngüsü artık tek metotta.)
    // ---------------------------------------------------------------
    static double gecerliOku(Scanner scanner, String soru, double min, double max, String hataMesaji) {
        double deger;
        do {
            System.out.print(soru);
            deger = scanner.nextDouble();
            if (deger < min || deger > max) {
                System.out.println(hataMesaji);
            }
        } while (deger < min || deger > max);
        return deger;
    }

    // ---------------------------------------------------------------
    // KT3: DİZİ ALIP TEK DEĞER DÖNDÜREN METOT
    // Dizideki tüm değerlerin toplamını döndürür.
    // ---------------------------------------------------------------
    static double toplam(double[] dizi) {
        double t = 0;
        for (int i = 0; i < dizi.length; i++) {
            t += dizi[i];
        }
        return t;
    }

    static void menuYazdir() {
        System.out.println();
        System.out.println("--- Burs Yönetim Sistemi ---");
        System.out.println("1 - Öğrenci");
        System.out.println("2 - Personel");
        System.out.println("3 - Misafir");
        System.out.println("0 - Çıkış");
    }

    // ---------------------------------------------------------------
    // AYIRT EDİCİ KURAL (Kural 7: kullanıcı türü) - ÖĞRENCİ AKIŞI
    // Verilen burs tutarını döndürür. Hak kazanmadıysa 0 döndürür.
    // ---------------------------------------------------------------
    static double ogrenciAkisi(Scanner scanner, double tabanBurs, double gelirSiniri) {
        // Double.MAX_VALUE: üst sınır yok demek
        double gelir = gecerliOku(scanner, "Aylık hane geliriniz (TL): ", 0, Double.MAX_VALUE,
                "Gelir negatif olamaz, tekrar girin.");
        double ortalama = gecerliOku(scanner, "Not ortalamanız (0.0 - 4.0): ", 0.0, 4.0,
                "Ortalama 0.0 ile 4.0 arasında olmalı, tekrar girin.");

        if (gelir <= gelirSiniri && ortalama >= 3.0) {
            double tutar = tabanBurs * 1.5;
            System.out.println("Tam burs kazandınız. Tutar: " + tutar + " TL");
            return tutar;
        } else if (gelir <= gelirSiniri && ortalama >= 2.0) {
            System.out.println("Kısmi burs kazandınız. Tutar: " + tabanBurs + " TL");
            return tabanBurs;
        } else {
            System.out.println("Maalesef burs kriterlerini sağlamıyorsunuz.");
            return 0;
        }
    }

    // ---------------------------------------------------------------
    // AYIRT EDİCİ KURAL (kullanıcı türü) - PERSONEL ŞİFRE GİRİŞİ
    // Şifre doğruysa true döndürür, hak biterse false döndürür.
    // ---------------------------------------------------------------
    static boolean personelGirisi(Scanner scanner, int personelSifresi, int maksimumDeneme) {
        boolean girisBasarili = false;

        for (int deneme = 1; deneme <= maksimumDeneme && !girisBasarili; deneme++) {
            System.out.print("Personel şifresi (" + deneme + ". deneme): ");
            int girilenSifre = scanner.nextInt();

            if (girilenSifre == personelSifresi) {
                girisBasarili = true;
            } else {
                System.out.println("Hatalı şifre! Kalan hakkınız: " + (maksimumDeneme - deneme));
            }
        }
        return girisBasarili;
    }

    // ---------------------------------------------------------------
    // AYIRT EDİCİ KURAL (kullanıcı türü) - PERSONEL AKIŞI
    // Yeni taban burs tutarını döndürür.
    // ---------------------------------------------------------------
    static double personelAkisi(Scanner scanner, double tabanBurs, double[] verilenBurslar, int basvuruSayisi) {
        System.out.println("Personel yetkisiyle giriş yapıldı.");
        System.out.println("Mevcut taban burs tutarı: " + tabanBurs + " TL");
        System.out.println("Bu oturumda dağıtılan toplam burs: " + toplam(verilenBurslar)
                + " TL (" + basvuruSayisi + " öğrenci)");

        // 0.01: "0'dan büyük" demek (en az 1 kuruş)
        double yeniBurs = gecerliOku(scanner, "Yeni taban burs tutarını belirleyin (TL): ", 0.01, Double.MAX_VALUE,
                "Burs tutarı 0'dan büyük olmalı, tekrar girin.");

        System.out.println("Sistem güncellendi. Yeni burs tutarı: " + yeniBurs + " TL");
        return yeniBurs;
    }

    // ---------------------------------------------------------------
    // AYIRT EDİCİ KURAL (kullanıcı türü) - MİSAFİR AKIŞI
    // ---------------------------------------------------------------
    static void misafirAkisi(double gelirSiniri) {
        System.out.println("Misafirler başvuru yapamaz, güncel gelir sınırı: " + gelirSiniri + " TL.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double tabanBurs = 2000.0;
        double gelirSiniri = 40000.0;
        int personelSifresi = 1234;
        int maksimumDeneme = 3;

        // KT3: VERİLER DİZİDE TUTULUR
        // Öğrencilere verilen burs tutarları bu dizide birikir.
        double[] verilenBurslar = new double[50];
        int basvuruSayisi = 0;

        int kullaniciTuru = -1;

        // 0 gözcü değerdir: girilince döngü biter.
        while (kullaniciTuru != 0) {

            menuYazdir();
            kullaniciTuru = (int) gecerliOku(scanner, "Kullanıcı türünüzü seçin: ", 0, 3,
                    "Geçersiz bir seçim yaptınız. Lütfen 0-3 arasında bir sayı girin.");

            if (kullaniciTuru == 1) {
                double verilen = ogrenciAkisi(scanner, tabanBurs, gelirSiniri);
                if (verilen > 0 && basvuruSayisi < verilenBurslar.length) {
                    verilenBurslar[basvuruSayisi] = verilen;
                    basvuruSayisi++;
                }

            } else if (kullaniciTuru == 2) {
                if (personelGirisi(scanner, personelSifresi, maksimumDeneme)) {
                    tabanBurs = personelAkisi(scanner, tabanBurs, verilenBurslar, basvuruSayisi);
                } else {
                    System.out.println("Deneme hakkınız bitti, ana menüye dönülüyor.");
                }

            } else if (kullaniciTuru == 3) {
                misafirAkisi(gelirSiniri);
            }
        }

        System.out.println("Programdan çıkılıyor. İyi günler!");
        scanner.close();
    }
}