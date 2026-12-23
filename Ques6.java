public class Ques6 {
    // Question for marks and percentage
    public static void main(String[] args) {
        int subject1=92;
        int subject2=88;
        int subject3=90;

        if (subject1<40 || subject2<40 || subject3<40){
            System.out.println("Fail");
        }
        else {
            double percentage=(subject1+subject2+subject3)/3.0;
            double score=percentage/10.0;
            System.out.println("Percentage : "+percentage);
            System.out.println("Score : "+score);
            if (score>=8.5){
                System.out.println("First Division with Distinction");
            }
            else if(score>=6.0){
                System.out.println("First Division");
            }
            else {
                System.out.println("Pass");
            }
        }
    }
}
