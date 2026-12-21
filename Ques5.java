import java.util.Scanner;

public class Ques5{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int creditScore=s.nextInt();
        double debt=s.nextDouble();
        int annualIncome=s.nextInt();

        if (creditScore<600){
            System.out.println("Loan Decision : Rejected ");
        }
       else if (creditScore<=749 && debt<=35 && annualIncome>=400000){
        System.out.println("Loan Decision :  Approved (Standard 11.5%)");
       }
       else if (creditScore>=750 && debt<=40){
        System.out.println("Loan Decision :  Approved (Prime 9.0%)");
       }
       else {
        System.out.println("Loan Decision : Manual Review");
       }
    }
}