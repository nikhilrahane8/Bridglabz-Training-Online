import java.util.HashSet;

public class NumberShelf {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        int[] codes={4,7,2,7,9,2,5};

        for (int i=0;i< codes.length;i++){
            if (set.contains(codes[i])){
                System.out.println("First Repeat Found : "+codes[i]+"(at Position"+(i+1)+")");
            return;
            }
           set.add(codes[i]);
        }
    }
}
