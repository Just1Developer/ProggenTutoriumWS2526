package edu.kit.kastel.tutorium8;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Recursion {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));
        System.out.println(contains(list, 3));
        System.out.println(contains(list, 5));
    }

    public static <T> boolean contains(List<T> list, T element) {
        if (list.isEmpty()) return false;

        T last = list.getLast();
        if (Objects.equals(last, element)) {
            return true;
        }

        list.removeLast();
        boolean result = contains(list, element);
        list.addLast(last);
        return result;
    }

}
