package edu.kit.kastel.tutorium10.streams;

public interface StreamMapper<T, G> {
    G map(T element);
}
