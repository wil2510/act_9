
package modelo;

public class rectangulo extends FigurasGeometricas {
    private double altura ; 
    private double base ;
    
     public rectangulo(double base, double altura) {
         this.base = base ; 
         this.altura = altura ; 
         this.nombre = "Rectángulo";
         
     }
     @Override
    public double calcularArea() {
        return base * altura;
    
}
}
 