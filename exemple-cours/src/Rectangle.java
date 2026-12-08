public class Rectangle {
    private float longueur;
    private float largeur;

    public Rectangle(float longueur, float largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public float Aire() {
        return longueur * largeur;
    }
    
    public float Perimetre() {
        return 2 * (longueur + largeur);
    }
    
    public float getLongueur() {
        return longueur;
    }

    public float getLargeur() {
        return largeur;
    }
}
