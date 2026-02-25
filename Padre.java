public class Padre{
    protected String nombre;
    protected int salario;


    public Padre(String nombre,int salario){
        this.nombre=nombre;
        this.salario=salario;
    }

    public void mostrarInfo(){
        System.out.println("Padre ");
        System.out.println("Nombre "+this.nombre);
        System.out.println("Salario "+this.salario);
    }
}