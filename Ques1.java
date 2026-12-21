import java.util.Scanner;

public class Ques1 {
    /*for under 3 lakh tax free
     for 3,00,001 to 7,00,000 pays 5%
     for 7,00,001 to 12,00,000 pays 10 %
     for above 12,00,000 15%

    */

     public static void main(String[] args) {
        
        double taxable_income=1400000.0;
        double tax=0.0;
        double cess=0.0;

        if (taxable_income <= 300000) {
            tax = 0;
        }
        else if (taxable_income <= 700000) {
            tax = (5 * (taxable_income - 300000)) / 100;
        }
        else if (taxable_income <= 1200000) {
            tax = (5 * (700000 - 300000)) / 100
                + (10 * (taxable_income - 700000)) / 100;
        }
        else {
            tax = (5 * (700000 - 300000)) / 100
                + (10 * (1200000 - 700000)) / 100
                + (15 * (taxable_income - 1200000)) / 100;
        }

        cess=(4*tax)/100;

        double total_tax=tax+cess;
        double take_home=taxable_income-total_tax;
        System.out.println(tax);
        System.out.println(cess);
        System.out.println(total_tax);
        System.out.println(take_home);



     }

}
