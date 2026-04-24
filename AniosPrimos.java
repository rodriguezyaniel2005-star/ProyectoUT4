public class AniosPrimos {
    /** 
     * @param args
     */
    public static void main(String[] args) {
        int primerPrimo = 0;
        int anio = 2008;
        primerPrimo = getPrimerPrimo(anio, primerPrimo);
        System.out.println("El primer año primo encontrado es " + primerPrimo);
        if (primerPrimo % 2 != 0) {
        } else System.out.println("que es un año par");
        if (primerPrimo > 2008) {
            if (primerPrimo < 2033) {
                System.out.println("y está comprendido entre 2008 y 2033");
            }
        }
        return;
    }
    /** 
     * @param anio
     * @param primerPrimo
     * @return int
     */
    private static int getPrimerPrimo(int anio, int primerPrimo) {
        while (anio <= 2033) {
            if (primerPrimo == 0) {
                boolean esPrimo = true;
                for (int i = anio - 1; i > 1; i--) {
                    if (anio % i == 0) {
                        esPrimo = false;
                    }
                }
                if (esPrimo) {
                    primerPrimo = anio;
                }
            }
            anio++;
            continue;
        }
        return primerPrimo;
    }
}
