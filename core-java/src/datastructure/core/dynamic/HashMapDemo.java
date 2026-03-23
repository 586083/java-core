package datastructure.core.dynamic;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapDemo {

    public static HashMap<String, String> getStringHashMap() {
        HashMap map  = new HashMap<String, String>();
        map.put("vishal", "20");
        map.put("sachin", "20");
        map.put("vaibhav", "20");
        return map;
    }

    public static void printHashMap(HashMap<String, String> map) {
        map.entrySet().stream().forEach(obj -> {
            IO.println("Key-" + obj.getKey() + "hashcode-" + obj.getKey().hashCode() );
            IO.println("Val" + obj.getValue() );
        });
    }

    public static void printHashMapIterator(HashMap<String, String> map) {
        Iterator<Map.Entry<String,String>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            IO.println(iterator.next().getKey() + "-" + iterator.next().getValue());
        }
    }


}
