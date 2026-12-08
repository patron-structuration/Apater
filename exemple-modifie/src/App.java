public class App {
    public static void main(String[] args) throws Exception {
        Carre carre = new Carre(5);
        System.out.println("Aire du carre : " + carre.Aire());
        System.out.println("Perimetre du carre : " + carre.Perimetre());
        
        AdaptRectangle adaptRectangle = new AdaptRectangle(new Rectangle(5, 10));
        System.out.println("Aire du rectangle : " + adaptRectangle.Aire());
        System.out.println("Perimetre du rectangle : " + adaptRectangle.Perimetre());
        
        
        AdaptTrapeze adaptTrapeze = new AdaptTrapeze(new Trapeze(5, 10, 7, 8, 9));
        System.out.println("Aire du trapeze : " + adaptTrapeze.Aire());
        System.out.println("Perimetre du trapeze : " + adaptTrapeze.Perimetre());

        AdaptCercle adaptCercle = new AdaptCercle(new Cercle(3));
        System.out.println("Aire du cercle : " + adaptCercle.Aire());
        System.out.println("Perimetre du cercle : " + adaptCercle.Perimetre());
    }
}
