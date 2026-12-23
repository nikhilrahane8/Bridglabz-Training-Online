import java.util.Scanner;

public class Ques4 {
    // Question for
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Season : ");
        char season=s.next().charAt(0);
        System.out.print("Temperature : ");
        int temperature=s.nextInt();

        if (season=='S'){
            if (temperature>28){
                System.out.println("Season : Summer | Temp : "+temperature+"C"+"-> Mode: High cool " );
            } else if (temperature>=23 && temperature<=28) {
                System.out.println("Season : Summer | Temp : "+temperature+"C"+"-> Mode: Eco cool " );
            }
            else {
                System.out.println("Season : Summer | Temp : "+temperature+"C"+"-> Mode: Fan Only " );
            }
        }
        else {
            if (temperature<16){
                System.out.println("Season : Winter | Temp : "+temperature+"C"+"-> Mode: High Heat " );
            } else if (temperature>=16 && temperature<=22) {
                System.out.println("Season : Winter | Temp : "+temperature+"C"+"-> Mode: Eco Heat " );
            }
            else {
                System.out.println("Season : Winter | Temp : "+temperature+"C"+"-> Mode: Fan only " );
            }
        }

    }
}
