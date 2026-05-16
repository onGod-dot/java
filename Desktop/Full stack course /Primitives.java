
import java.util.Arrays;
import java.util.List;

public class Primitives{
    public static void main (String[] args){
        String sentence = "This is a java tutorials for beginners";
        String words[] = sentence.split(" ");
        List<String> list = Arrays.asList(words) ;
        System.out.println(list);
        System.out.println(words[3]);
    }
}