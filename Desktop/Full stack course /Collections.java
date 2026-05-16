import java.util.ArrayList;
import java.util.List;

public class Collections {
    public static void main (String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(30);
        list.add(2);
        list.add(-11);
        list.add(9);

        System.out.println(list);
        java.util.Collections.sort(list);
        System.out.println(list);
    }
}
