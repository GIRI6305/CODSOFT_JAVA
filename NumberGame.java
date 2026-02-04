import java.util.Scanner;

class NumberGame 
{
    static Scanner sc=new Scanner(System.in);

    public static void main(String [] args)
    {
        boolean play = true;
        
        // to provide score for user out of 10
        int score = 0;

        while(play)
        {
            // to generate random number
            int random=(int)(Math.random()*100)+1;
            int count=0;

            int limit = 10;

            boolean flag=true;

            do
            {
                // for user input to guess number
                System.out.println("Enter your guess : " );
                int n=sc.nextInt();
                count++;

                // if number matches
                if(n==random)
                {
                    System.out.println("Number is Guessed");
                    System.out.println("Turns taken : "+count);

                    // scoring process
                    score = score + (limit - count + 1);

                    flag=false;
                }
                
                // if number is less
                else if(n<random)
                {
                    System.out.println("You guessed less");
                }
                
                // if number is big
                else 
                {
                    System.out.println("you guessed more");
                }

                if(count == limit && flag)
                {
                    System.out.println("You have reached maximum attempts");
                    System.out.println("The number was : " + random);
                    flag = false;
                }

            }while(flag);

            System.out.println("Your score for this round : " + score);

            System.out.println("Do you want to play again? (yes/no)");
            String choice = sc.next();

            if(!choice.equalsIgnoreCase("yes"))
            {
                play = false;
            }
        }

        System.out.println("Your total score : " + score);
    }
}
