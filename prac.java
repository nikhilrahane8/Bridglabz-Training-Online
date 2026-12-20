import java.util.*;
public class prac{


    public  static void AveragePeak(){
        Scanner s=new Scanner(System.in);
        int[] n=new int[6];
        for (int i=0;i<n.length;i++){
            n[i]=s.nextInt();

        }
        int maxi=0;
        int maxd=0;
        int total=0;
        for (int i=0;i<n.length;i++){
            if (n[i]>maxi){
                maxi=n[i];
                maxd=i;
            }
            total=total+n[i];
        }
        double average=total/6.0;
        int count=0;
        for (int i=0;i<n.length;i++){
            if (n[i]>average){
                count++;
            }
           
        }
         System.out.println(average+" units");
            System.out.println("Month "+(maxd+1)+" ("+maxi+" units)");
            System.out.println(count);

        }
        
    
    public static void main(String[] args) {
        AveragePeak();
    }
}