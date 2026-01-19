package Task3;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class TreeSet {
    public static void main(String[] args) {
        Set<Integer> numbers = new java.util.TreeSet<>();
        numbers.add(1);
        numbers.add(3);
        numbers.add(2);
        numbers.add(5);

        List<Integer> number  = new ArrayList<>(numbers);
        System.out.println(number.get(3));
    }

}
