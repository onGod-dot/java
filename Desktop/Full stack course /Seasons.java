import java.util.Scanner;

public class Seasons {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your number of the month ");
        int month = scanner.nextInt();

        String season = null;

        switch (month){
            case 11:
            case 0:
            case 1:
            season = "Winter";
            break;

        case 2:
        case 3:
        case 4:
         season = "Spring";
         break;

        case 5:
        case 6:
        case 7:
         season = "Summer";
         break;

        case 8:
        case 9:
        case 10:
         season = "fall";
         break;

        default:
          season = "Invalid input .. we have only 12 months start from 0 soo only 11 input is allowed";

        }
        System.out.println("The season is "+ season);
        scanner.close();
        
        
    }
}