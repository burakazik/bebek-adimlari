import java.util.Scanner;

public class Menu2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secim;
        int islemSayisi = 0;
        
        do {
            System.out.println("1) Kitap ara  2) Odunc al  3) Iade et  0) Cikis");
            secim = scanner.nextInt();
            
            switch (secim) {
                case 1:
                    System.out.println("Kitap ara");
                    islemSayisi++;
                    break;
                case 2:
                    System.out.println("Odunc al");
                    islemSayisi++;
                    break;
                case 3:
                    System.out.println("Iade et");
                    islemSayisi++;
                    break;
                case 0:
                    System.out.println("Cikis");
                    break;
                default:
                    System.out.println("Gecersiz secim");
                    break;
            }
        } while (secim != 0);
        
        System.out.println("Islem sayisi: " + islemSayisi);
        
        scanner.close();
    }
}