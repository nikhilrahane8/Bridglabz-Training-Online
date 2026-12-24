public class Ques3 {

    public static void main(String[] args) {
        int[][] arr={{3, 7, 8}, {9, 11, 13}, {15, 16, 17}};

        for (int i=0;i<arr.length;i++){
            int min=arr[i][0];

            int col=0;
            for (int j=0;j<arr[i].length;j++){
                if (arr[i][j]<min){
                    min=arr[i][j];
                    col=j;
                }
            }
            int max=min;
            boolean check=true;
            for (int j=0;j<arr[i].length;j++){
                if (arr[j][col]>max){
                    check=false;
                }
            }
            if (check){
                System.out.println(max);
            }
        }
    }
}
