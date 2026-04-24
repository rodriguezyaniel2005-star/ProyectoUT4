public class Main {

    /** 
     * @param args
     */
    public static void main(String[] args) {

        Cono c1 = new Cono(0, 0);
        Cono c2 = new Cono(0, 0);
        Cono c3 = new Cono(0, 0);

        c1.pedirRadio();
        c2.pedirRadio();
        c3.pedirRadio();


        c1.mostrarArea();
        c1.mostrarVolumen();

        float v1 = c1.calcularVolumen();
        float v2 = c2.calcularVolumen();
        float v3 = c3.calcularVolumen();

        if (v1 > v2 && v1 > v3) {
            System.out.println("El cono 1 es el mayor");
        } else if (v2 > v3) {
            System.out.println("El cono 2 es el mayor");
        } else {
            System.out.println("El cono 3 es el mayor");
        }
    }
}