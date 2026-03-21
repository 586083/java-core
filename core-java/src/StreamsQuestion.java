import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamsQuestion {

    public static List<Integer> filterEvenNumber(List<Integer> integerList) {
        if(integerList == null || integerList.size() == 0)
            return integerList;
        return integerList.stream().filter(n -> n%2 ==0).collect(Collectors.toList());
    }

    public static int findMaxNumber(List<Integer> integerList) {
        if(integerList == null || integerList.size() == 0)
            return 0;
        Comparator<Integer> reverseOrder = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2.compareTo(o1);
            }
        };
        return integerList.stream().sorted(reverseOrder).findFirst().orElse(0);
    }

    public static List<Integer> findDuplicates(List<Integer> integerList) {
        if(integerList == null || integerList.size() == 0)
            return integerList;
        //return integerList.stream().collect(Collectors.groupingBy(x->x, Collectors.counting())).entrySet().stream().filter(x -> x.getValue() > 1).map(x -> x.getKey()).collect(Collectors.toList());
        Set<Integer> unique = new HashSet<>();
        return integerList.stream().filter(x -> !unique.add(x)).collect(Collectors.toList());
    }

    public static String concatenateString(List<String> input) {
        if(input == null || input.size() == 0)
            return "";
        return input.stream().reduce((s1,s2) -> s1.concat(" "+s2)).orElse("");
    }
}
