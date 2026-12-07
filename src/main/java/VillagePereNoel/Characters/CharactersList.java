package VillagePereNoel.Characters;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CharactersList {

    private static CharactersList list;
    private final ArrayList<Character> value = new ArrayList<>();

    private CharactersList() {}

    public static synchronized CharactersList getInstance() {
        if (list == null) {
            list = new CharactersList();
        }
        return list;
    }

    public synchronized void add(Character c) {
        if (c != null) {
            value.add(c);
        }
    }

    public synchronized boolean remove(Character c) {
        return value.remove(c);
    }

    public synchronized List<Character> getValue() {
        return Collections.unmodifiableList(new ArrayList<>(value));
    }
}