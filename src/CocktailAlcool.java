public class CocktailAlcool extends Cocktail {// CocktailAlcool hérite de la classe Cocktail avec extends
    private double degréAlcool;

    public CocktailAlcool(String nom, double prix, double degréAlcool) {
        super(nom, prix);
        this.degréAlcool = degréAlcool;
    }

    @Override// Ici @Override change le comportement de la méthode afficher de la classe parente Cocktail
    public void afficher() {
        System.out.println("Degré d'alcool: " + degréAlcool + " %");
    }
}