package edu.kit.kastel.tutorium7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ListSummarizer {

    public void summarizeList(List<? extends Exception> list) {
        StringBuilder builder = new StringBuilder();
        for (var e : list) {
            builder.append(e);
        }
        String finished = builder.toString();
        System.out.println(finished);
    }

    @SuppressWarnings("all")
    public <T> void copy(List<T> list) {
        var newList = new ArrayList<T>();
        for (int i = 0; i < list.size(); i++) {
            newList.add(list.get(i));
        }

    }

}
