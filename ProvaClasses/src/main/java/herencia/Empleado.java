package herencia;

public class Empleado extends Persona {
    int numDeTrabajo;
    String cargo;
    double sueldo;

    public Empleado () {
    }

    public Empleado(int id, String nombre, String apellido, String domicilio, String telefono, int numDeTrabajo, String cargo, double sueldo) {
        super(id, nombre, apellido, domicilio, telefono);
        this.numDeTrabajo = numDeTrabajo;
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public int getNumDeTrabajo() {
        return numDeTrabajo;
    }

    public void setNumDeTrabajo(int numDeTrabajo) {
        this.numDeTrabajo = numDeTrabajo;
    }
}
