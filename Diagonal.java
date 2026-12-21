public class Diagonal {
   // Diagonal Sum
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};

       int i=0;
       int j=0;
       int diag1Sum=0;
       int diag2Sum=0;
       while (i<arr.length && j<arr[i].length){
              diag1Sum=diag1Sum+arr[i][j];
              i++;
              j++;
       }
       i=0;
        j=arr[i].length-1;
       while (i<arr.length && j>=0){
              diag2Sum=diag2Sum+arr[i][j];
              i++;
              j--;
       }
       System.out.println(diag1Sum);
       System.out.println(diag2Sum);

    }
}