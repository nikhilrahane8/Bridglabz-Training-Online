import java.util.Arrays;

public class Ques6 {
    public static void main(String[] args) {
      int[][]  grid= {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};

      boolean[] row=new boolean[grid.length];
      boolean[] col=new boolean[grid[0].length];

      for (int i=0;i<grid.length;i++){
          for (int j=0;j<grid.length;j++){
              if (grid[i][j]==0){
                  row[i]=true;
                  col[j]=true;
              }
          }
      }
        for (int i=0;i<grid.length;i++){
            for (int j=0;j<grid.length;j++) {

                if (row[i] || col[j]){
                    grid[i][j]=0;
                }
            }
        }
        System.out.println(Arrays.deepToString(grid));


    }
}
