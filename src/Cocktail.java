public class Cocktail {
    private String nom;
    private double prix;

    public Cocktail(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public void afficher() {
        System.out.println("Cocktail: " + nom + " | Prix: " + prix + " €");
    }
}