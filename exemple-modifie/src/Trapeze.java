public class Trapeze {
    private float grandBase;
    private float petitBase;
    private float haut;
    private float côté1;
    private float côté2;

    public Trapeze(float grandBase, float petitBase, float haut, float côté1, float côté2) {
        this.grandBase = grandBase;
        this.petitBase = petitBase;
        this.haut = haut;
        this.côté1 = côté1;
        this.côté2 = côté2;
    }

    public float Aire() {
        return 0.5f * (grandBase + petitBase) * haut;
    }

    public float Perimetre() {
        return grandBase + petitBase + côté1 + côté2;
    }
}
