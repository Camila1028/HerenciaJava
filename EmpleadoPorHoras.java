package EjecutaEmpleado;

public class EmpleadoPorHoras extends Empleado {
    private int horasTrab;
    private double cuotaHora, sueldoQnaHoras;

    public EmpleadoPorHoras(String nombreEmp, String deptoEmp, String puestoEmp, int horasTrab, double cuotaHora) {
        super(nombreEmp, deptoEmp, puestoEmp);
        this.horasTrab = horasTrab;
        this.cuotaHora = cuotaHora;
    }
     public void calcularSueldoQnaPorHoras(){
        sueldoQnaHoras = horasTrab * cuotaHora;
     }
     public double getSueldoQnaHoras() {
         return sueldoQnaHoras;
     }
}
