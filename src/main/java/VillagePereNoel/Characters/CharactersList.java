package VillagePereNoel.characters;

import java.util.ArrayList;


public class CharactersList {

    private static CharactersList list;
    private ArrayList<Character> value = new ArrayList<>();

    private CharactersList() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }

    }

    public static synchronized CharactersList getInstance() {

        if (list == null) {
            list = new CharactersList();
        }
        return list;
    }
}
    
