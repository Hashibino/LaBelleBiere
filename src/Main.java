public class Main {
    public static void main(String[] args) {
        CocktailAlcool b1 = new CocktailAlcool("Mojito", 8.0, 12.5);
        CocktailAlcool b2 = new CocktailAlcool("Martini", 15.0, 9.99);
        CocktailAlcool b3 = new CocktailAlcool("Whiskey Sour", 20.0, 13.99);
        CocktailSansAlcool c1 = new CocktailSansAlcool("Virgin Mojito", 6.5, "Fruitée");
        CocktailSansAlcool c2 = new CocktailSansAlcool("Smoothie Fraise", 5.0, "Sucré");
        CocktailSansAlcool c3 = new CocktailSansAlcool("Eau pétillante", 2.0, "SansSucre");

        b1.afficher();
        b2.afficher();
        b3.afficher();
        c1.afficher();
        c2.afficher();
        c3.afficher();
    }
}