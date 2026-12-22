import java.util.Arrays;

public class Ques5 {

    public static void main(String[] args) {
         int[] arr={1,2,3,4,5,6};
         int k=2;
         int left=0;
         int right=arr.length-1;
         while (left<right){
             int temp=arr[left];
             arr[left]=arr[right];
             arr[right]=temp;
             left++;
             right--;

         }

         left=0;
         right=arr.length-k-1;

         while (left<right){
             int temp=arr[left];
             arr[left]=arr[right];
             arr[right]=temp;
             left++;
             right--;
         }

         left=arr.length-k;
         right= arr.length-1;
        while (left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
