public class Main {

    public static void main(String[] args) {
        Madre madre = new Madre("Teresa", 1450);
        madre.calcularSalario();
        System.out.println("------------------------");

        Hija hijo = new Hija("michelle", 1500, 500);
        hijo.calcularSalario();

    }
}