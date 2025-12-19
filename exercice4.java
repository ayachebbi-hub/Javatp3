package tp3;
class Complexe {

    private double re;
    private double im;

    // Constructeur
    Complexe(double re, double im) {
        this.re = re;
        this.im = im;
    }

    // Méthode info
    String info() {
        return "<re:" + re + ", im:" + im + ">";
    }

    // Produit (méthode normale)
    Complexe produit(Complexe z) {
        return new Complexe(
            re * z.re - im * z.im,
            re * z.im + im * z.re
        );
    }
 // Produit (méthode static surchargée)
    static Complexe produit(Complexe z1, Complexe z2) {
        return new Complexe(
            z1.re * z2.re - z1.im * z2.im,
            z1.re * z2.im + z1.im * z2.re
        );
    }
}