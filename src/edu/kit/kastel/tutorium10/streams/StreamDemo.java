package edu.kit.kastel.tutorium10.streams;

import java.util.List;
import java.util.StringJoiner;

@SuppressWarnings("all")
public class StreamDemo {

    public static void main(String[] args) {

        var list = List.of("abc", "1", "2", "3", "4", "5", "6", "7", "9", "8", "10");

        var newList = new Stream<>(list)
                .map(s -> {
                    try {
                        return Integer.parseInt(s);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .filter(i -> i != null)
                .filter(i -> i % 2 == 0)
                .map(i -> i * 2)
                .map(i -> String.valueOf(i))
                .toList();



        printList(list);
        printList(newList);


    }

    public static void printList(List<?> list) {
        StringJoiner joiner = new StringJoiner(", ");
        list.forEach(element -> joiner.add(element.toString()));
        System.out.printf("[%s]%n", joiner);
    }

}
