import java.util.Arrays;
import java.util.List;
import java.util.LinkedList;


public class LinkedListWrapper {
    public static void main(String[] args) {
        Integer[] array = {5, 4, 3, 4, 1};
        List<Integer> list = Arrays.asList(array);
        LinkedList<Integer> lList = new LinkedList<Integer>(list);

        System.out.println(lList.toString());
    }
}
