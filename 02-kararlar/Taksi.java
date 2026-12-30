import java.util.Scanner;

public class Taksi {
    public static void main(String[] args) {
        
        
        final double ACILIS_UCRETI = 30.0;
        final double KM_UCRETI = 20.0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Gidilen Yol (km) :");      
        double km = scanner.nextDouble();

        
         System.out.print("Saati :");
        int saat = scanner.nextInt();

        double ucret = ACILIS_UCRETI + (KM_UCRETI * km);

        if (saat >= 0) {
            if (saat <= 5) {
                ucret = ucret * 1.5;
            }
        }

        System.out.printf("Ucret: %.2f\n", ucret);

        scanner.close();
    }
}