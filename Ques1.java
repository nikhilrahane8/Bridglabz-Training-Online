public class Ques1 {

    public static void main(String[] args) {
       int[] arr={1534,240,370};
       for (int i=0;i<arr.length;i++){
           String s=String.valueOf(arr[i]);
           int p=s.length();
           int j=0;
           int sum=0;
           while (j<s.length()){
               sum=sum+(int)Math.pow((s.charAt(j)-'0'),p);
               j++;
           }
           if (sum==arr[i])
           {
               System.out.println(arr[i] +" Special Match");
           }
           else {
               System.out.println(arr[i]+" Regular");
           }
       }
    }
}
