import java.util.Scanner;

public class Ques3{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int day=s.nextInt();
        int month=s.nextInt();
        int year=s.nextInt();
        int maxiDays=31;

       boolean isLeapYear = (year % 4 == 0) &&
             (year % 100 != 0 || year % 400 == 0);


        switch (month) {
            case 2:
                if (isLeapYear){
                    maxiDays=29;
                }
                else {
                    maxiDays=28;
                }
            case 4:
                maxiDays=30;

            case 6:
                maxiDays=30;

            case 8:
                maxiDays=30;
            
            case 10:
                maxiDays=30;

            default:
                break;
        }
        if (day<maxiDays){
            day++;
        }
        else {
            day=1;

            if (month==12){
                month=1;
                year++;
            }
            else {
                month++;
            }
        }
        System.out.println(day+"-"+ month + "-"+year);

    }
}