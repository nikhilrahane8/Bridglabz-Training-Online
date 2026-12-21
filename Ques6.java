import java.util.Scanner;

public class Ques6{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int loaves=s.nextInt();
        int buns=s.nextInt();

        double total=(loaves*40.0)+(buns*15.0)+5;
        System.out.println("Bread Loaves : Rs "+ loaves*40.0 +"\nBuns : Rs "+buns*15.0+"\nCarry Bag Fee : Rs 5.0\nTotal Payable : Rs "+total);

    }
}