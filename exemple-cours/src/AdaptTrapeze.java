public class AdaptTrapeze implements Icarre {
    public Trapeze trapeze;
    
    public AdaptTrapeze(Trapeze trapeze) {
        this.trapeze = trapeze;
    }

    @Override
    public float Aire() {
        return trapeze.Aire();
    }

    @Override
    public float Perimetre() {
        return trapeze.Perimetre();
    }
    
}
