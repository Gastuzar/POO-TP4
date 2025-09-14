package poo.tps;


public class SistDeGestion {


    public static void main(String[] args) {
        Empleado empleado1 = new Empleado(1, "Julian", "Gerente", 1000000);
        Empleado empleado2 = new Empleado("Pedro", "Operario");
        Empleado empleado3 = new Empleado("Paula", "Auxiliar");
        
        
        
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println(empleado3.toString());
        
        //aumento con porcentaje
        empleado1.actualizarSalario(30.0);
        //aumento con cantidad fija
        empleado2.actualizarSalario(450000);
        //aumento con porcentaje
        empleado3.actualizarSalario(15.0);
        
        System.out.println("");
        
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println(empleado3.toString());
        
         //total de empleados creados
        System.out.println("Total de empleados: " + Empleado.mostrarTotalEmpleados());
    }
    
}
