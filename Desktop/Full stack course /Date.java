
import java.time.LocalDate;

public class Date{
    public static void main(String[] args){
        LocalDate now = LocalDate.now();
        System.out.println(now.getMonthValue());
    }
}