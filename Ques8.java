import java.util.Scanner;

public class Ques8 {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int eggsCollected=s.nextInt();
        System.out.println("Total eggs : "+eggsCollected);
        System.out.println("Full Trays (12) : "+(eggsCollected/12));
        System.out.println("Leftover eggs : "+ eggsCollected%12);
    }
}