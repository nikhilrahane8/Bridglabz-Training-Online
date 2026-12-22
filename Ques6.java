public class Ques6 {
    public static void main(String[] args) {
       int a=4;

       for (int i=0;i<a;i++){
           for (int k=0;k<a-i-1;k++){
               System.out.print(" ");
           }
           for (int m=0;m<2*i+1;m++){
               System.out.print("*");
           }

           System.out.println();
       }
    }
}
