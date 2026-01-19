package Task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HashSet {
    public static void main(String[] args) {
        Set<String> cities = new java.util.HashSet<>();
        cities.add("Sumqayit");
        cities.add("Baki");
        cities.add("Sumqayit");
        cities.add("Gence");
        cities.add("Elet");
        System.out.println(cities);

        List<String> city = new ArrayList<>();
        //city.forEach(System.out::println);
        city.addAll(cities);
        city.forEach(System.out::println);

        System.out.println(city.get(0));
        System.out.println(city.remove(2));
        System.out.println("=============");



    }
}
