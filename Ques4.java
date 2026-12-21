import java.util.Scanner;

public class Ques4{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int h=s.nextInt();
        int m=s.nextInt();

        double hAngle = (h % 12) * 30 + m * 0.5;
        double mAngle=m * 6*1.0;
        double angle=Math.abs(hAngle-mAngle);

        if (angle>180){
            angle=360-angle;
        }
        System.out.println(angle);
    }
}