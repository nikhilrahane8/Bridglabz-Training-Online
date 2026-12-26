import java.util.Arrays;

public class GridMultiplication {

    public static void main(String[] args) {
        int[][] volumeGrid={{1,2},{3,4}};
        int[][] pricingGrid={{5,6},{7,8}};
        int[][] product=new int[2][2];

        for (int i=0;i<volumeGrid.length;i++){
            for (int j=0;j< pricingGrid.length;j++){
                int sum=0;
                for (int k=0;k< volumeGrid.length;k++){
                    sum=sum+volumeGrid[i][k]*pricingGrid[k][j];
                }
                product[i][j]=sum;
            }
        }
        System.out.println(Arrays.deepToString(product));
    }
}
