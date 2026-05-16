import java.util.Scanner;

public class Hexagon {
    public static void main(String[] args){
        Scanner scanner  = new Scanner(System.in);

        System.out.println("Enter your side :");
        double side = scanner.nextDouble();

        double area = (6 * Math.pow(side,2)/4 * Math.tan(Math.PI / 6));

        System.out.println("the area of hexagon of side "+ side +" is " + area);
        
        scanner.close();
    }
    
}
