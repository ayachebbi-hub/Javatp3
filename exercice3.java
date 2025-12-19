package tp3;
class Point {

    private double x, y;

    // Constructeur
    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Méthode static distance
    static double distance(Point p1, Point p2) {
        return Math.sqrt(
            Math.pow(p1.x - p2.x, 2) +
            Math.pow(p1.y - p2.y, 2)
        );
    }

    // Méthode affiche
    void affiche() {
        System.out.println("p = (" + x + " , " + y + ")");
    }
}
