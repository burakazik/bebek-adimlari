import java.util.Scanner;

public class EnBuyuk {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Birinci sayiyi giriniz: ");
        int sayi1 = scanner.nextInt();
        System.out.print("Ikinci sayiyi giriniz: ");
        int sayi2 = scanner.nextInt();
        System.out.print("Ucuncu sayiyi giriniz: ");
        int sayi3 = scanner.nextInt();

        int enBuyuk = sayi1;

        if (sayi2 > enBuyuk) {
            enBuyuk = sayi2;
        }

        if (sayi3 > enBuyuk) {
            enBuyuk = sayi3;
        }

        System.out.println("En buyuk: " + enBuyuk);

        scanner.close();
    }
}