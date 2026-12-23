import java.util.Scanner;

public class Ques2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter room type : ");
        char roomTypes=s.next().charAt(0);
        double rates=0.0;

         switch (roomTypes){

             case 'S':
                 rates=rates+2500;
                 break;

             case 'D':
                 rates=rates+4000;
                 break;

             case 'U':
                 rates=rates+7000;
                 break;

             default :

         }
        System.out.print("Enter Nights : ");
         int nights=s.nextInt();
        System.out.print("Peak Season : ");
         boolean peakSeason=s.nextBoolean();
        System.out.print("Weekend : ");
         boolean weekend=s.nextBoolean();
        System.out.print("Breakfast : ");
         boolean breakfast=s.nextBoolean();

         if (peakSeason){
             rates=rates+(rates*25)/100;
         }
         if (weekend){
             rates=rates+500;
         }
         if (breakfast){
             rates=rates+350;
         }
        System.out.println("Nightly Rate : Rs "+rates);
        System.out.println(nights+"-Night Total : Rs "+rates*nights);








        }
    }

