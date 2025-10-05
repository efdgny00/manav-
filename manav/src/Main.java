import java.util.Scanner;
public class Main {
    static void main() {
        Scanner input = new Scanner(System.in);
        double Armut = 2.14, Elma = 3.67, Domates = 1.11, Muz = 0.95, patlıcan = 5.00;
        double kg, sonucArmut,sonucDomates,sonucMuz,sonucElma,sonucPat;

        System.out.print("Armut kaç kilo?: ");
        kg = input.nextInt();
        sonucArmut = (double) (Armut * kg);
        System.out.println("ücret: " + sonucArmut + "Tl");

        System.out.print("Domates kaç kilo?: ");
        kg = input.nextInt();
        sonucDomates = (double) (Domates * kg);
        System.out.println("ücret: " + sonucDomates + "TL");

        System.out.print("Muz kaç kilo?: ");
        kg = input.nextInt();
        sonucMuz = (double) (Muz * kg);
        System.out.println("ücret: " +sonucMuz + "TL");

        System.out.print("Elma kaç kilo?: ");
        kg = input.nextInt();
        sonucElma = (double) (Elma * kg);
        System.out.println("ücret: " + sonucElma + "TL");

        System.out.print("Muz kaç kilo?: ");
        kg = input.nextInt();

        sonucPat = (double) (patlıcan * kg);
        System.out.println("ücret: " + sonucPat + "Tl");

        double toplam = (double) (sonucElma + sonucMuz + sonucArmut + sonucDomates + sonucPat);
        System.out.println("toplam tutar: "+ toplam + "Tl");

    }
}