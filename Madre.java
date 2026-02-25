public class Madre {
    //Atributos
    protected String nombre;
    protected int salario;

    //Constructor
    public Madre(String nombre, int salario){
        this.nombre = nombre;
        this.salario = salario;

    }

    //Metodo de la Mama
    public void calcularSalario(){
        System.out.println("Hola soy la Mama ");
        System.out.println("Mi nombre es  "+this.nombre);
        System.out.println("Mi salario es  "+this.salario);

    }
}