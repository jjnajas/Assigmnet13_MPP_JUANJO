
package prob2;

import java.util.*;

public class GroupUtil {


    public static Group<?> copy(Group<?> group) {
        return copyHelper(group);
    }


    private static <T> Group<T> copyHelper(Group<T> group) {

        List<T> elements = new ArrayList<>(group.getElements());

        Group<T> grp = new Group<T>(
                group.getSpecialElement(),
                elements
        );

        return grp;
    }

    // Test using main method
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(0, 1, 2, 3, 4);

        Group<Integer> group = new Group<>(0, list);

        System.out.println("Original group:");
        System.out.println(group);

        Group<?> copiedGroup = GroupUtil.copy(group);

        System.out.println("Copied group:");
        System.out.println(copiedGroup);
    }
}
