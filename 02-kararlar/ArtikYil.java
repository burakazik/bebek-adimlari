import java.util.Scanner;

public class ArtikYil {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Yil giriniz: ");
        int yil = scanner.nextInt();

        if (yil % 4 == 0) {
            if (yil % 100 == 0) {
                if (yil % 400 == 0) {
                    System.out.println(yil + " artik yil");
                } else {
                    System.out.println(yil + " artik yil degil");
                }
            } else {
                System.out.println(yil + " artik yil");
            }
        } else {
            System.out.println(yil + " artik yil degil");
        }

        scanner.close();
    }
}