public class Hijo extends Padre{
    protected int bono;

    public Hijo(String nombre,int salario,int bono){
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
        System.out.println("Salario final "+(this.bono+this.salario));
    }
}