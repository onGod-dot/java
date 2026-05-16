import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class fibonacciSeries{
    public static void main(String[] args) throws IOException{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("enter your number of terms");
        int num = Integer.parseInt(reader.readLine());
        
        int first = 0, second = 1 , next ;
        System.out.print("fibonacci Series :" + first + " "+ second);
        
        for(int i = 2 ; i < num ; i++){
            next = first + second ;
            System.out.print(" " + next);
            first = second;
            second = next;
            
        }
    
    }
}





