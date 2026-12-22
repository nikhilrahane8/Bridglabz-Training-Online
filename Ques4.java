public class Ques4 {

    public static void main(String[] args) {
        int[][] arr={{10,20,30},{40,50,60},{70,80,90}};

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
        System.out.println("Primary : "+diag1Sum);
        System.out.println("Secondary : "+diag2Sum);
    }
}
