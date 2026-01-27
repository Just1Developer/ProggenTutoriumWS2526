package edu.kit.kastel.tutorium10.streams;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Stream<T> {

    private final List<T> elements;

    public Stream(Collection<T> collection) {
        elements = new ArrayList<>(collection);
    }

    public Stream<T> filter(StreamFilter<T> filter) {
        List<T> newElements = new ArrayList<>();
        for (T element : elements) {
            if (filter.keep(element)) newElements.add(element);
        }
        return new Stream<>(newElements);
    }

    // Stream vom Typ T --> Stream vom Typ G

    public <G> Stream<G> map(StreamMapper<T, G> mapper) {
        List<G> newElements = new ArrayList<>();
        for (T element : elements) {
            G newElement = mapper.map(element);
            newElements.add(newElement);
        }
        return new Stream<>(newElements);
    }

    public List<T> toList() {
        return new ArrayList<>(elements);
    }

    public Stream<T> forEach(StreamRunnable<T> runnable) {
        for (T element : elements) {
            runnable.run(element);
        }
        return this;
    }

}
