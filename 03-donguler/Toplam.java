import java.util.Scanner;

public class Toplam {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int toplam = 0;
        int adet = 0;
        
        int sayi = scanner.nextInt();
        
        while (sayi != 0) {
            toplam += sayi;
            adet++;
            
            sayi = scanner.nextInt();
        }
        
        System.out.println("Toplam: " + toplam);
        System.out.println("Adet: " + adet);
        
        scanner.close();
    }
}