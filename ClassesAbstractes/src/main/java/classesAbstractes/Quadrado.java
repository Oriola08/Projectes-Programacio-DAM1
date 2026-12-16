package classesAbstractes;

public class Quadrado implements Figura, Dibujable{

    private double lado;

    public Quadrado() {
    }

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        double area = lado * lado;
        return area;
    }

    @Override
    public void dibujar() {
        System.out.println("Hola Puc dibuixar un  quadrat");
    }
}
