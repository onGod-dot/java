
public class Fut{
    public static void main(String[] args ){
       double fv = futureValue(10000, 0.08, 20);
       System.out.println(fv);

    }

    private static double futureValue(double i, double pv, int n) {
        double fv = pv * Math.pow(1 + i, n);
        return fv;
    }
}
    

