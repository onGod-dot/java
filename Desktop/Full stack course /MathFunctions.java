import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class MathFunctions {
    public static void main(String[] args) throws IOException{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter the number your want a log of :");
        double num = Double.parseDouble(reader.readLine());

        System.out.println("Enter the number you want a square root of :");
        double num2 = Double.parseDouble(reader.readLine());

       double log = Math.log(num);
       double  SquareRoot = Math.sqrt(num2);

        System.out.println("Your log of " + num + " is " + log );
        System.out.println("the square root of " + num2 + " is " + SquareRoot);
    }
    
}
