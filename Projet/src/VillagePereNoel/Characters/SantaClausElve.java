package Projet.src.VillagePereNoel.Characters;

public class SantaClausElve extends Character {

    private boolean inImpStage ;
    private final String normalSound = "Joyeux Noël !"  ;
    private final String impSound = " Gnaheinhein !" ;

    SantaClausElve(String name, Gender gender, int age) { super(name, gender, age); this.inImpStage = false ; }

    @Override
    public String makeSound() {

        if(!inImpStage){

            return normalSound ;

        }

        return impSound ;
       
    } 

    


    
    
}
