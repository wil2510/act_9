
package modelo;


public class triangulo extends FigurasGeometricas {
    private double base;
    private double altura;

    public triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
        this.nombre = "Triángulo";
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}