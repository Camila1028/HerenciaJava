package EjecutaEmpleado;

import java.util.ArrayList;
import java.util.Scanner;
public class EjecutaEmpleado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombreEmp, deptoEmp, puestoEmp, d;
        double sueldoMensual, cuotaHora;
        int horasTrab, emp;
        ArrayList<String> empleados = new ArrayList<>();

        System.out.println("Buen día, desea ingresar un empleado: ");
        d = sc.next();

        while (d.equalsIgnoreCase("si")) {
            System.out.println("Ingrese que tipo de empleado desea consultar:");
            System.out.println("1 = Empleado Asalariado" + "\n2 = Empleado por horas");
            emp = sc.nextInt();
            if (emp == 1) {
                sc.nextLine();
                System.out.println("Ingrese nombre del empleado: ");
                nombreEmp = sc.nextLine();
                System.out.println("Ingrese el departamento del empleado: ");
                deptoEmp = sc.nextLine();
                System.out.println("Ingrese el puesto que ocupa el empleado: ");
                puestoEmp = sc.nextLine();
                System.out.println("Ingrese el sueldo mensual del empleado: ");
                sueldoMensual = sc.nextDouble();

                EmpleadoAsalariado empleado = new EmpleadoAsalariado(nombreEmp, deptoEmp, puestoEmp, sueldoMensual);
                empleado.calcularSueldoQnaAsal();
                empleados.add("Tipo de empleado: Asalariado - " + "Nombre: " + empleado.nombreEmp + " - Sueldo:" + empleado.getSueldoQnalAsal());
                System.out.println("\n--Cargando información--");
                 try {
                    Thread.sleep(3000);
                } catch(InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Nombre: " + empleado.getNombreEmp());
                System.out.println("Departamento: " + empleado.getDeptoEmp());
                System.out.println("Puesto: " + empleado.getPuestoEmp());
                System.out.println("Su sueldo es " + empleado.getSueldoQnalAsal());
                System.out.println("-----------------------------------------------------");
            }
            else if (emp == 2) {
                sc.nextLine();
                System.out.println("Ingrese nombre del empleado: ");
                nombreEmp = sc.nextLine();
                System.out.println("Ingrese el departamento del empleado: ");
                deptoEmp = sc.nextLine();
                System.out.println("Ingrese el puesto que ocupa el empleado: ");
                puestoEmp = sc.nextLine();
                System.out.println("Ingrese las horas trabajadas: ");
                horasTrab = sc.nextInt();
                System.out.println("Ingrese la cuota que se le paga por hora: ");
                cuotaHora = sc.nextDouble();

                EmpleadoPorHoras empleado = new EmpleadoPorHoras(nombreEmp, deptoEmp, puestoEmp, horasTrab, cuotaHora);
                empleado.calcularSueldoQnaPorHoras();
                empleados.add("Tipo de empleado: Por Horas - " + "Nombre: " + empleado.nombreEmp + " - Sueldo:" + empleado.getSueldoQnaHoras());
                System.out.println("\n--Cargando información--");
                try {
                    Thread.sleep(3000);
                } catch(InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Nombre: " + empleado.getNombreEmp());
                System.out.println("Departamento: " + empleado.getDeptoEmp());
                System.out.println("Puesto: " + empleado.getPuestoEmp());
                System.out.println("Su sueldo es: " + empleado.getSueldoQnaHoras());
                System.out.println("-----------------------------------------------------");
            } else{
                System.out.println("Opción invalida "); 
            }
            try {
                    Thread.sleep(2000);
                } catch(InterruptedException e) {
                    e.printStackTrace();
                }   
            System.out.println("\nBuen día, desea ingresar un empleado: ");
            d = sc.next();
        }
        System.out.println("\nDesea ver la lista de empleados? ");
        d = sc.next();
        if (d.equalsIgnoreCase("si") ) {
            System.out.println("--------Empleados--------");

            for (int i = 0; i < empleados.size(); i++){
                    System.out.println(empleados.get(i));
    
                }
        }
        System.out.println("\nQue tenga buen dia");
    }
    
}
