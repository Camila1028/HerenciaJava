package EjecutaEmpleado;

public class EmpleadoAsalariado extends Empleado{
    private double sueldoMensual, sueldoQnalAsal;

    public EmpleadoAsalariado(String nombreEmp, String deptoEmp, String puestoEmp, double sueldoMensual) {
        super(nombreEmp, deptoEmp, puestoEmp);
        this.sueldoMensual = sueldoMensual;
    }

    public void calcularSueldoQnaAsal(){
        sueldoQnalAsal = sueldoMensual / 2;
    }

    public double getSueldoQnalAsal() {
        return sueldoQnalAsal;
    }

    
}
