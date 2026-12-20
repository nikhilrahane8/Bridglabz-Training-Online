public class prac3{
    

    public static void findAverage(){
        int[][] arr={{80,70,90},{60,80,70},{100,90,80}

        };

        

        // for students
       for (int i=0;i<3;i++){
          int sum=0;
        for (int j=0;j<3;j++){
             sum=sum+arr[i][j];
        }
          System.out.println("student"+(i+1)+" "+sum/3.0);
       }
       // for subject
        for (int i=0;i<3;i++){
          int sum=0;
        for (int j=0;j<3;j++){
             sum=sum+arr[j][i];
        }
       System.out.println("subject"+(i+1)+" "+sum/3.0);
       }



    }
    public static void main(String[] args) {
        findAverage();
    }
}
  for (;;){
      System.out.println("hi");
  }