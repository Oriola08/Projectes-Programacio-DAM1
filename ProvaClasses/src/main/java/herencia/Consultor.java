package herencia;

public class Consultor extends Persona {
    int numConsultor;
    int nombreConsultor;

    public Consultor() {
    }

    public Consultor(int id, String nombre, String apellido, String domicilio, String telefono, int numConsultor, int nombreConsultor) {
        super(id, nombre, apellido, domicilio, telefono);
        this.numConsultor = numConsultor;
        this.nombreConsultor = nombreConsultor;
    }

    public int getNumConsultor() {
        return numConsultor;
    }

    public void setNumConsultor(int numConsultor) {
        this.numConsultor = numConsultor;
    }

    public int getNombreConsultor() {
        return nombreConsultor;
    }

    public void setNombreConsultor(int nombreConsultor) {
        this.nombreConsultor = nombreConsultor;
    }
}
