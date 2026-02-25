public class Main{
    public static void main (String[] args){

        Padre Angel = new Padre("Angel", "10,000");
        Angel.mostrarInfo();

        Hijo Miguel = new Hijo("Miguel", "15,000", "5,000");
        Miguel.mostrarInfo();

    }
}