import java.util.Scanner;
public class NotOrtalamasi {
    public static void main(String[]args){
        Scanner not = new Scanner(System.in);
        System.out.print("Matematik notunuzu giriniz: ");
        double matDegeri = not.nextDouble();
        System.out.println("Türkçe notunuzu giriniz:");
        double turkceNotu = not.nextDouble();
        System.out.println("Ortalamanız: " + (matDegeri + turkceNotu) / 2);
    
    }
}

