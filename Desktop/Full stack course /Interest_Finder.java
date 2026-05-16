 import java.util.Scanner;

 public class Interest_Finder{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // options
        System.out.println("How may I help you ");
        System.out.println("1.Calculate Principal Amount (P)");
        System.out.println("2.Calculate the Rate of Interest (R)");
        System.out.println("3.Calculate the Time (T)");
        System.out.println("4.Calculate the simpleInterest ");
        System.out.print("Enter your choice(1/2/3/4)");
        int choice = input.nextInt();

        double principal, rate ,time ,SimpleInterest;

    switch (choice){
         case 1:
            //Principal amount 
              System.out.println("enter Simple Interest ");
              SimpleInterest = input.nextDouble();
              System.out.println("enter Rate of Interest :");
              rate = input.nextDouble();
              System.out.println("Enter Time in years :");
              time = input.nextDouble();

              principal = (SimpleInterest * 100) / rate * time;
              System.out.println("Your Principal Amount " + principal );

            break;

        case 2:
            //Rate of interest 
            System.out.println("enter Simple Interest :");
            SimpleInterest = input.nextDouble();
            System.out.println("ENter principal amount :");
            principal = input.nextDouble();
            System.out.println("enter time in years: ");
            time = input.nextDouble();
            
            rate = (SimpleInterest * 100) / (principal * time);
            System.out.println("Your rate is " + rate);
            break;

        case 3:
            // Time 
            System.out.println("Enter your SimpleInterest:");
            SimpleInterest= input.nextDouble();
            System.out.println("Enter your Principal amount :");
            principal = input.nextDouble();
            System.out.println("enter your rate in years :");
            rate = input.nextDouble();

            time = (SimpleInterest * 100) / (principal * rate);
            System.out.println("Your time is " + time);
            break;

        case 4:
            // finding Simple Interest 
            System.out.println("Enter your Principal amount :");
            principal = input.nextDouble();
            System.out.println("Enter your rate in years :");
            rate = input.nextDouble();
            System.out.println("Enter your time in years :");
            time = input.nextDouble();

            SimpleInterest = (principal * rate * time) / 100;
            System.out.println("Your simple interest is " +SimpleInterest);
            break;

        default:
            System.out.println("Invalid input ");
        }
        input.close();


   }
 }
