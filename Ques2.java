public class Ques2{
    public static void main(String[] args) {
        char zone='E';
        double weight=60.0;
        String priority="Yes";
        String hazard="Yes";

        double zoneCharge=0.0;
        double heavyFee=0.0;
        double hazardfee=0.0;
       
        double total=0.0;


        
        // for pricing over zone
        if (zone=='E'){
            System.out.println(weight*18);
            zoneCharge=weight*18;
        }
        else if (zone=='W'){
            System.out.println(weight*14);
            zoneCharge=weight*14;
        }
        else if (zone=='N'){
            System.out.println(weight*12);
            zoneCharge=weight*12;
        }
        else{
            System.out.println(weight*15);
            zoneCharge=weight*15;
        }

        //for heavy fee
        if (weight>50){
            System.out.println((10*zoneCharge)/100);
            heavyFee=(10*zoneCharge)/100;
        }

        

        // for hazardous

        if (hazard.equals("Yes")){
            System.out.println(500.0);
            hazardfee=500.0;

        }
        total=zoneCharge+heavyFee+hazardfee;
        // for priority
        if (priority.equals("Yes")){
            total=1.25*total;
        }
  System.out.println(total);

    }
}