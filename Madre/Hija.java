public class Hija extends Madre{
    //Atributos para la hija 
    protected int bono;

    // constructor 
    public Hija(String nombre,int salario, int bono){
      
       // llamar al constructor de la Mama

       super(nombre, salario);

       //constructor hija
       this.bono = bono;
       
    }
    //sobrecarga de metodos/ Polimorfismo
    @Override
    public void calcularSalario (){
        System.out.println("Soy la Heredera del Empleo");
        System.out.println("Mi nombre es  "+this.nombre);
        System.out.println("Mi salario es  " +this.salario);
        System.out.println("Mi bono " +this.bono);
        int suma = salario+bono;
        System.out.println("Tu salario total es "+ suma);
        

    }

}