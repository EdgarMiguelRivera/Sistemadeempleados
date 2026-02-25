public class Hijo extends Padre{
    protected String bono;

    public Hijo(String nombre,String salario,String bono){
        super(nombre,salario);
        this.bono=bono;
    }

    @Override
    public void mostrarInfo(){
        System.out.println("..............");
        System.out.println("Hijo ");
        System.out.println("Nombre "+this.nombre);
        System.out.println("Salario "+this.salario);
        System.out.println("Bono "+this.bono);
    }
}