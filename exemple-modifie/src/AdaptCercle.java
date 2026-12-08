public class AdaptCercle implements Icarre {
    public Cercle cercle;

    public AdaptCercle(Cercle cercle) {
        this.cercle = cercle;
    }

    @Override
    public float Aire() {
        return cercle.Surface();
    }

    @Override
    public float Perimetre() {
        return cercle.Circonference();
    }
}
