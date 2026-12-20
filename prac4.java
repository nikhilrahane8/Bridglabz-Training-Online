
import java.util.*;

public class prac4{
     public static void occurence(){
        int [] arr={3,1,3,2,1,3,4};
        HashMap<Integer,Integer> map=new HashMap<>();
        for (int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i], 0)+1);

        }
        for (Map.Entry<Integer,Integer> ent:map.entrySet()){
            int val=ent.getKey();
            int freq=ent.getValue();
            System.out.println(val+"->"+freq+" players");
        }
     }
     public static void main(String[] args) {
        occurence();
     }
}