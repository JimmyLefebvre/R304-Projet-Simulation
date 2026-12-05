package VillagePereNoel.Batiments;

import java.util.ArrayList;

import VillagePereNoel.Characters.Character;

public class Chalet extends Batiment {
    private String occupantsGender;

    public Chalet() {
        super();
        this.setName("Chalet dortoir");
        this.setSurface(60);
        this.setWelcomingCapacity(8);
        this.setPresentCharacters(new ArrayList<Character>());
        this.occupantsGender = null;
    }

    public String getOccupantsGender() {
        return occupantsGender;
    }
    public void setOccupantsSex(String occupantsGender) {
        this.occupantsGender = occupantsGender;
    }

    public boolean isAllowed(Character character) {
        if (character instanceof Humanoid && character.getGender()==this.getOccupantsGender()) {
            return(true);
        }
        return false;
    }

    @Override
    public boolean welcome(Character character) {
        if this.isAllowed(character){
            return super.welcome(character) ;
        }
        return false;
    }
    public void performActivities() {
        for (int i = 0; i<this.getNbPresentCharacters;++i){
            this.getPresentCharactersIndex(i).setXmasMagicStatus(i.getXmasMagicStatus+1)
            this.getPresentCharactersIndex(i).setTirednessStatus(i.getTirednessStatus+1)
        }
    }

}
