package tp3;
class XYZ {

    private int x;
    private static int y;
    private int z;

    // Constructeur sans paramètre
    XYZ() {
        x = 0;
        y++;
        z = y;
    }

    // Constructeur avec paramètre
    XYZ(int x) {
        this.x = x;
        y++;
        z = y;
    }

    // Méthode affiche
    void affiche() {
        System.out.println("x = " + x + ", y = " + y + ", z = " + z);
    }
    }

    class TestXYZ {

        public static void main(String[] args) {

            XYZ a = new XYZ();
            a.affiche();

            XYZ b = new XYZ(1);
            a.affiche();
            b.affiche();
        }
    }
