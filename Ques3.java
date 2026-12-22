import java.util.Arrays;

public class Ques3 {
    public static void main(String[] args) {
      int[] arr={0, 14, 0, 28, 9, 0, 35};

      int p=0;
      for (int i=0;i<arr.length;i++){
          if (arr[i]!=0){
              arr[p]=arr[i];
              p++;
          }
      }
      for (int i=p;i<arr.length;i++){
          arr[i]=0;
      }
        System.out.println(Arrays.toString(arr));
    }
}
