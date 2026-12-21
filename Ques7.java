import java.util.Scanner;

public class Ques7 {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        double distance=s.nextDouble();
        double mileage=s.nextDouble();
        double petrolPrice=s.nextDouble();
        int friends=s.nextInt();

        double litresNeeded=distance/mileage;
        System.out.println("Fuel Needed : "+litresNeeded+"L");
        System.out.println("Total Fuel Cost : Rs "+litresNeeded*petrolPrice);
        System.out.println("Share per head : Rs "+(litresNeeded*petrolPrice)/friends);

    }
}