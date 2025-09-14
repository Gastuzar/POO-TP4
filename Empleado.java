
package poo.tps;

public class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    //contador estatico global para los empleados nuevos
    private static int totalEmpleados = 0;
    //id automatico
    private static int idAutomatico = 1;
    
    //para cada empleado
    public Empleado(int id, String nombre, String Puesto, double salario){
        this.id =  id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados ++;
    }
    public Empleado(String nombre, String puesto){
        this.id =  idAutomatico++;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 500000;
        totalEmpleados ++;
    }
    
    //getters y setters

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    //metodo p/salario
    public void actualizarSalario(double porcentaje){
    this.salario += this.salario * porcentaje / 100;
    }
    public void actualizarSalario(int cantidad){
        this.salario += cantidad;
    }

    // toString para representar objetos
    @Override
    public String toString(){
        
        return "Empleado [ID=" + id + ", Nombre=" + nombre + ", Puesto=" + puesto + ", Salario=" + salario + "]";
        
}
    //mostrar contador
    public static int mostrarTotalEmpleados(){
        return totalEmpleados;
    }
}
