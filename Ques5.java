import java.util.Scanner;

public class Ques5 {
    // Question for  permission code
    public static void main(String[] args) {
        boolean view=false;
        boolean edit=false;
        boolean delete=false;


        Scanner s=new Scanner(System.in);

        int permissionCode=s.nextInt();
        int code=permissionCode;

        if (permissionCode>=4){
            delete=true;
            permissionCode=permissionCode-4;
        }
        if (permissionCode>=2){
            edit=true;
            permissionCode=permissionCode-2;
        }
        if (permissionCode>=1){
            view=true;

        }

        System.out.print("Code "+code);
        if (view){
            System.out.print(" || View : Yes");
        }
        else System.out.print(" || View : No");

        if (edit){
            System.out.print(" || Edit : Yes");
        }
        else System.out.print(" || Edit : No");

        if (delete){
            System.out.print(" || Delete : Yes");
        }
        else System.out.print(" || Delete : No");




    }
}
