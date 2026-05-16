import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GradeConverter {
    public static void main(String[] args) throws IOException{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter your grade (A - F)");
        char grade = reader.readLine().toUpperCase().charAt(0);

        int numericGrade;

        switch(grade){
            case 'A':
            numericGrade = 1;
            break;

            case 'B':
            numericGrade = 2;
            break;

            case 'C':
            numericGrade = 3;
            break;

            case 'D':
            numericGrade = 4;
            break;

            case 'E':
            numericGrade = 5;
            break;

            case 'F':
            numericGrade = 6;
            break;

            default:
            System.out.println("Invalid grade");
            return;
        }
        System.out.println("Your grade is " + numericGrade);

    }
    
}
