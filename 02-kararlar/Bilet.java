import java.util.Scanner;

public class Bilet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Yasinizi giriniz: ");
        int yas = scanner.nextInt();

        if (yas <= 6) {
            System.out.println("Bilet: 0 TL");
        } else if (yas <= 17) {
            System.out.println("Bilet: 80 TL");
        } else if (yas >= 65) {
            System.out.println("Bilet: 60 TL");
        } else {
            System.out.print("Ogrenci misiniz? (e/h): ");
            String ogrenci = scanner.next();
            
            if (ogrenci.equalsIgnoreCase("e")) {
                System.out.println("Bilet: 80 TL");
            } else {
                System.out.println("Bilet: 150 TL");
            }
        }

        scanner.close();
    }
}