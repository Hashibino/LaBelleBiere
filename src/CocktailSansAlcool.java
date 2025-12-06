public class CocktailSansAlcool extends Cocktail {// CocktailAlcool hérite de la classe Cocktail avec extends
    private String type;

    public CocktailSansAlcool(String nom, double prix, String type) {
        super(nom, prix);
        this.type = type;
    }

    @Override// Ici @Override change le comportement de la méthode afficher de la classe parente Cocktail
    public void afficher() {
        super.afficher();
        System.out.println("Type: " + type);
    }
}