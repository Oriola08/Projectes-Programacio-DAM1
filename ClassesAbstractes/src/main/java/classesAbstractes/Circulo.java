package classesAbstractes;

public class Circulo implements Figura, Rotable, Dibujable{

    private double radio;

    public Circulo() {
    }

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        double pi = 3.14;
        double area = radio * pi * radio;
        return area;
    }

    @Override
    public void dibujar() {
        System.out.println("Hola Puc dibuixar un  cercle");
    }

    @Override
    public void rotar() {
        System.out.println("Hola Puc rotar un  cercle");
    }
}
