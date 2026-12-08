public class AdaptRectangle implements Icarre {
    public Rectangle rectangle;
    
    public AdaptRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }

    @Override
    public float Aire() {
        return rectangle.Aire();
    }

    @Override
    public float Perimetre() {
        return rectangle.Perimetre();
    }
}
