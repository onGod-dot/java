import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Maps{
    public static void main (String[] args){
        Map<String , String> address = new LinkedHashMap<>();
        address.put("street", "123 Main St");
        address.put("city", "New York");
        address.put("state", "NY");
        address.put("country", "USA");

        System.out.println(address.size());
        System.out.println(address.get("city"));
        }
  }
