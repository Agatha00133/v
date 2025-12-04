import java.util.Scanner;
public class Grade{
       
       public static void main(String[] args){
       Scanner input = new Scanner(System.in);

       System.out.println("enter first score: ");
       int Score1 = input.nextInt();

       System.out.println ("enter second score : ");
       int Score2 = input.nextInt();

       System.out.println ("enter third score :");
       int Score3 = input.nextInt();

       System.out.println ("enter fourth score : ");
       int Score4 = input.nextInt();

       System.out.println ("enter fifth score : ");
       int Score5 = input.nextInt();


//     inttotal = (double)total /5.0;
        double Total = Score1+Score2+Score3+Score4+Score5;
       



        double average = Total / 5;
        
        if(average >= 70 )
        System.out.println ("Excellent");

        if(average >= 60)
        System.out.println("very good");

        if(average >= 45)
        System.out.println ("good");
else
        
      System.out.println ("needs improvement");
   } 
   
   }
