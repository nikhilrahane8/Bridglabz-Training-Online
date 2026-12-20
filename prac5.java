public class prac5{
  public static void main(String[] args) {
    
  
    int[] arr={1,2,4,5,6};
    int missing=6;
    for (int i=0;i<arr.length;i++){
        if (arr[i]!=i+1){
            missing=i+1;
            break;
        }
    }
    System.out.println(missing);
}
}