package EjecutaEmpleado;

public class Empleado {
    protected String nombreEmp, deptoEmp, puestoEmp;

    public Empleado(String nombreEmp, String deptoEmp, String puestoEmp) {
        this.nombreEmp = nombreEmp;
        this.deptoEmp = deptoEmp;
        this.puestoEmp = puestoEmp;
    }

    public String getNombreEmp() {
        return nombreEmp;
    }

    public String getDeptoEmp() {
        return deptoEmp;
    }

    public String getPuestoEmp() {
        return puestoEmp;
    }
    
   
}