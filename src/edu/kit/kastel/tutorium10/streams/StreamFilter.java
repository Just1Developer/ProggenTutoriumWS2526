package edu.kit.kastel.tutorium10.streams;

public interface StreamFilter<T> {
    boolean keep(T element);
}
