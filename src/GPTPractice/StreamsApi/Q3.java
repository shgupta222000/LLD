package GPTPractice.StreamsApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//✅ Problem 3: Flatten a list of lists using flatMap()
public class Q3 {
    public static void main(String[] args) {
        List<List<Integer>> listoflists = Arrays.asList(Arrays.asList(1,2),Arrays.asList(3,4),Arrays.asList(5,6));
        List<Integer> flatlist = listoflists.stream().flatMap(list->list.stream()).collect(Collectors.toList());

        System.out.println(flatlist);
    }
}
