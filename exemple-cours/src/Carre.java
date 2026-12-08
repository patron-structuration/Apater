public class Carre implements Icarre {
    private float cote;
    
    public Carre(float cote) {
        this.cote = cote;
    }
    
    @Override
    public float Aire() {
        return cote * cote;
    }
    
    @Override
    public float Perimetre() {
        return 4 * cote;
    }

}
