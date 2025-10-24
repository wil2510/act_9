
package modelo;


public class circulo extends FigurasGeometricas {
    private double radio ;
    
    public circulo (double radio){ 
        this.radio = radio ;
        this.nombre = "Círculo";
       
}
    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }
      @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    
}
}
