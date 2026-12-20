public class prac2 {

    public static void main(String[] args) {
        int[] arr={4, -15, 6, 9, 7, 11};

        int skip=0;
        for (int i=0;i<arr.length;i++){
            if (arr[i]<-10){
                skip=arr[i];
            }
            if (arr[i]>8){
                System.out.println("skip "+ skip);
                System.out.println("Halt "+ arr[i]);
                break;
            }
        }
    }
}