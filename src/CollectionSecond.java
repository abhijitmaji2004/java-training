import java.util.*;

public class CollectionSecond {
    public static void main(String[] args){
        List<Integer> l1 = new ArrayList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        System.out.println("Array List is:" + l1);

        Set<Integer> s1 = new HashSet<>();
        s1.add(1);
        s1.add(15);
        s1.add(20);
        s1.add(29);
        System.out.println("HashSet is:" + s1);

        Map<Integer, String> m1 = new HashMap<>();
        m1.put(1, "Abhijit");
        m1.put(2, "Arijit");
        m1.put(3, "Santanu");
        m1.put(4, "Sahil");
        System.out.println("HashMap is:" + m1);
        for (Map.Entry<Integer, String> entry: m1.entrySet()){
            Integer key = entry.getKey();
            String value = entry.getValue();
        }
    }
}
