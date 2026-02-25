public class Padre{
    protected String nombre;
    protected String salario;


    public Padre(String nombre,String salario){
        this.nombre=nombre;
        this.salario=salario;
    }

    public void mostrarInfo(){
        System.out.println("Padre ");
        System.out.println("Nombre "+this.nombre);
        System.out.println("Salario "+this.salario);
    }
}