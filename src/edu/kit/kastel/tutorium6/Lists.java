package edu.kit.kastel.tutorium6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lists {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(45);
        list.remove((Integer) 45);
        list.add(0, 5);
        list.add(0, 6);
        list.add(0, 7);

        BetterList betterList = new BetterLinkedList();
        removeFirstElement(betterList);
    }

    public static void removeFirstElement(BetterList list) {
        list.removeFirst();
    }

}
