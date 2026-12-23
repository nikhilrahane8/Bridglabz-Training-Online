import java.util.Scanner;

public class Ques1 {

// Quuadratic equation

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        int c=s.nextInt();
        double d=0.0;

        if (a!=0){
            d=(b*b-4*a*c)*1.0;
        }
        System.out.println("Discriminant : "+ d);
        if (d>0){
            System.out.println("Nature : Two Real Roots");
            double root1=(-b+Math.sqrt(d))/2*a;
            double root2=(-b-Math.sqrt(d))/2*a;
            System.out.println("Root 1 : "+root1+"\nRoot 2 : "+root2);
        }
        else if (d<0){
            System.out.println("Nature : No Real Roots");
        }
        else {
            System.out.println("Prints one repeated root");
            double root=(-b+Math.sqrt(d))/2*a;
        }
    }
}
