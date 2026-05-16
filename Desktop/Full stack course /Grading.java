 import java.io.BufferedReader;
 import java.io.IOException;
 import java.io.InputStreamReader;

 public class Grading{
    public static void main (String [] args ) throws IOException{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter your exam Score:");
        int score = Integer.parseInt(reader.readLine());

    if(score <= 100 && score >= 90){
            System.out.println("You got an A ");
        } else if (score < 90 && score >= 80 ){
            System.out.println("You got a B ");

        }else if(score <80 && score >= 70){
            System.out.println("You got a C ");
        }else if (score < 70 && score >= 60){
            System.out.println("You got a D ");
        }else {
            System.out.println("You got an F ");
        }
    }
 }