public class NumberFactorization {
    public static void main(String[] args) {
        int n=450;
        int c=n;
        int d=2;

        while (d<=Math.sqrt(c) && n>1){
            if (n%d==0){
                n=n/d;
                System.out.print(d+", ");

            }
            else {
                d++;
            }
        }
    }
}
