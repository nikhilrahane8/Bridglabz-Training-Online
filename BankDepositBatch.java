public class BankDepositBatch {
    public static void main(String[] args) {
        int[] deposit={500,0,1200,99999,300};
        boolean skip=false;
        int sum=0;

        for (int i=0;i<deposit.length;i++){
            if (deposit[i]==0){
                skip=true;
            }
            if (deposit[i]==99999){
                if (skip){
                    System.out.println("Skipped canceled slip");

                }
                System.out.println("Emergency freeze triggered");
                System.out.println("Audited Valid Total : "+sum);
                break;
            }
            sum=sum+deposit[i];
        }
    }
}
