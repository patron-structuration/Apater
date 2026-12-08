public class Cercle {
    private float rayon;

    public Cercle(float rayon) {
        this.rayon = rayon;
    }

    public float Surface() {
        return (float) (Math.PI * rayon * rayon);
    }

    public float Circonference() {
        return (float) (2 * Math.PI * rayon);
    }

    public float getRayon() {
        return rayon;
    }
}
