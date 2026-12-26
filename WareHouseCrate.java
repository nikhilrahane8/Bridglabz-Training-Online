public class WareHouseCrate {
    public static void main(String[] args) {
        int[] weights={1,7,3,6,5,6};

        int sum=0;
        for (int i=0;i< weights.length;i++){
            sum=sum+weights[i];
        }
        int leftSum=0;
        for (int i=0;i< weights.length;i++){


            if (leftSum==(sum-leftSum-weights[i])){
                System.out.println("Balance Point : Slot "+(i+1)+" Weight "+weights[i]);
                return;
            }
            leftSum=leftSum+weights[i];
        }
        System.out.println("No Balance Point");
    }
}
