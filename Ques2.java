public class Ques2 {

    public static void main(String[] args) {
        int count=0;
         for (int i=11;i<30;i++){

             boolean check=true;
             for (int j=2;j<i/2;j++){

                 if (i%j==0){
                    check=false;
                    break;

                 }
             }
             if (check){
                 count++;
                 System.out.println(i);
             }

         }
        System.out.println("count : "+ count);
    }
}
