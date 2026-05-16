public class MyMath {
    public static void main(String[] args) {
       double area  = areaOfTriangle(10 , 2.5); 
       System.out.println(area); 
    }
    public static double areaOfTriangle(int base , double height ){
        double area = (base * height)/2 ;
        return area;  
    }
}
