import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MyCollections {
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

        iteration(args);
        forLoop(args);
        Increment(args);
    }
    private static void iteration(String[] args){
        List<String> names = Arrays.asList("Ricky","Lucy","Fred","Ethel");

        java.util.Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

    }

    private static void forLoop(String[] args){
        List<String> names = Arrays.asList("Ricky","Lucy","Fred","Ethel");
        for (String name:names){
            System.out.println(name);
        }

    }
    
    private static void Increment(String[] args){
        List<String> names = Arrays.asList("Ricky","Lucy","Fred","Ethel");
        for (int i = 0; i < names.size() ; i++){
            System.out.println(i + "=" + names.get(i));
        }
    }
}
