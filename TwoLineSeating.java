public class TwoLineSeating {
    public static void main(String[] args) {
        int[][] grid={{8,2,6},{3,5,7},{4,9,2}};
        int target=0;
        for (int i=0;i<grid[0].length;i++){
            target=target+grid[0][i];
        }
        boolean rows=true;
        boolean cols=true;
        boolean diagonals=true;

        // if rows have target value
        for (int i=1;i<grid.length;i++){
            int sum=0;
            for (int j=0;j<grid[i].length;j++){
                sum=sum+grid[i][j];
            }
            if (sum!=target){
                rows=false;
                System.out.println("Magic Square is Not valid");
                return;
            }
        }
        // if cols have target value

        for (int i=0;i<grid.length;i++){
            int sum=0;
            for (int j=0;j<grid[i].length;j++){
                sum=sum+grid[j][i];
            }
            if (sum!=target){
                cols=false;
                System.out.println("Magic Square is Not valid");
                return;
            }
        }

        // if diagonals have target sum
        int m=0;
        int n=0;
        int sum=0;
        while (m< grid.length && n<grid[m].length){
            sum=sum+grid[m][n];
            m++;
            n++;
        }
        if (sum!=target){
            diagonals=false;
            System.out.println("Magic square is not valid");
            return;
        }
         m=0;
         n=grid.length-1;
         sum=0;
        while (m< grid.length && n<grid[m].length){
            sum=sum+grid[m][n];
            m++;
            n--;
        }
        if (sum!=target){
            diagonals=false;
            System.out.println("Magic square is not valid");
            return;
        }

        System.out.println("Magic Square Check : Valid (Target Sum : "+target+")");

    }
}
