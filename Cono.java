import javax.swing.JOptionPane;

/**
 * Clase que representa un cono
 */
/**
 * Clase que representa un cono y calcula sus propiedades geométricas.
 */
public class Cono {

    private float radio;
    private float altura;

    /**
     * Construye un cono con el radio y la altura especificados.
     *
     * @param radio longitud del radio del cono
     * @param altura longitud de la altura del cono
     */
    public Cono(float radio, float altura) {
        this.radio = radio;
        this.altura = altura;
    }

    /**
     * Obtiene el radio del cono.
     *
     * @return longitud del radio
     */
    public float getRadio() {
        return radio;
    }

    /**
     * Obtiene la altura del cono.
     *
     * @return longitud de la altura
     */
    public float getAltura() {
        return altura;
    }
    

    /**
     * Establece una nueva longitud para el radio del cono.
     *
     * @param radio nueva longitud del radio
     */
    public void setRadio(float radio) {
        this.radio = radio;
    }

    /**
     * Establece una nueva longitud para la altura del cono.
     *
     * @param altura nueva longitud de la altura
     */
    public void setAltura(float altura) {
        this.altura = altura;
    }

    /**
     * Calcula el área de la base del cono.
     *
     * @return área de la base
     */
    public float calcularAreaBase() {
        return (float) (Math.PI * radio * radio);
    }

    /**
     * Calcula el volumen del cono.
     *
     * @return volumen del cono
     */
    public float calcularVolumen() {
        return (1.0f / 3.0f) * (float) (Math.PI * radio * radio * altura);
    }

    /**
     * Solicita al usuario la longitud del radio mediante un cuadro de diálogo.
     */
    public void pedirRadio() {
        radio = Float.parseFloat(JOptionPane.showInputDialog("Introduce el radio"));
    }

    /**
     * Solicita al usuario la longitud de la altura mediante un cuadro de diálogo.
     */
    public void mostrarArea() {
        JOptionPane.showMessageDialog(null, "Área base: " + calcularAreaBase());
    }

    /**
     * Muestra el volumen del cubo en un cuadro de diálogo.
     */
    public void mostrarVolumen() {
        JOptionPane.showMessageDialog(null, "Volumen: " + calcularVolumen());
    }
}
