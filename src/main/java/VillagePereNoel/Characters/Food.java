package VillagePereNoel.Characters;

/**
 * Aliments disponibles dans le village et leur valeur nutritionnelle.
 */
public enum Food {
    COOKIE(20),
    HOT_CHOCOLATE(25),
    MARSHMALLOW(10),
    OATMEAL(40),
    CANDY_CANE(15),
    CANDY(10);

    private final int nutritionalValue;

    Food(int nutritionalValue) {
        this.nutritionalValue = nutritionalValue;
    }

    public int getNutritionalValue() {
        return nutritionalValue;
    }
}