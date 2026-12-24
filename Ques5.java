public class Ques5 {
    public static void main(String[] args) {
       int[] arr={-2, 1, -3, 4, -1, 2, 1, -5};
       int streak=0;
       int maxi=arr[0];
       for (int i=0;i<arr.length;i++){
           streak=Math.max(arr[i],(streak+arr[i]));
           maxi=Math.max(streak,maxi);
       }
        System.out.println(maxi);
    }
}
