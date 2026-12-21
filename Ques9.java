import java.util.Scanner;

public class Ques9 {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);

        double tempCelsius=s.nextDouble();
        double farenheit=(tempCelsius*9.0)/5.0+32.0;
        System.out.println("Celsius : "+tempCelsius+"C");
        System.out.println("Farenheit : "+farenheit+"F");
        if (tempCelsius>=37.5){
            System.out.println("Status : Fever");
        }
        else {
             System.out.println("Status : Normal");
        }
    }
}