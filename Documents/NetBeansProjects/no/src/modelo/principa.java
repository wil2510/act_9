
package modelo;

/**
 *
 * @author SENA
 */
public class principa {
    public static void main(String[] args) {
        FigurasGeometricas circulo = new circulo(5);
        FigurasGeometricas rectangulo = new rectangulo(4, 6);
        FigurasGeometricas triangulo = new triangulo(3, 5);

        circulo.mostrarInfo();
        System.out.println("Área: " + circulo.calcularArea());

        rectangulo.mostrarInfo();
        System.out.println("Área: " + rectangulo.calcularArea());

        triangulo.mostrarInfo();
        System.out.println("Área: " + triangulo.calcularArea());
    }
}

