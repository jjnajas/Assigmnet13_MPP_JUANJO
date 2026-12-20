package Prob5;

import java.util.*;

public class GenericUtils {

    public static <T extends Comparable<? super T>>
    T secondSmallest(List<? extends T> list) {

        if (list == null || list.size() < 2) {
            throw new IllegalArgumentException(
                    "List must contain at least two elements"
            );
        }

        T smallest = list.get(0);
        T secondSmallest = null;

        for (int i = 1; i < list.size(); i++) {

            T current = list.get(i);

            if (current.compareTo(smallest) < 0) {
                secondSmallest = smallest;
                smallest = current;
            }
            else if (secondSmallest == null ||
                    current.compareTo(secondSmallest) < 0) {
                secondSmallest = current;
            }
        }

        return secondSmallest;
    }

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(5, 2, 8, 1, 4);

        List<String> words =
                Arrays.asList("pear", "apple", "orange");

        System.out.println(secondSmallest(numbers));
        System.out.println(secondSmallest(words));
    }
}
