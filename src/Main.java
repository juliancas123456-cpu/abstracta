public class Main {
    public static void main(String[] args) {

        Carro carro1 = new Carro("Toyota", 2022);
        Carro carro2 = new Carro("Honda", 2021);

        carro1.encender();
        carro1.revisarMotor();
        carro1.cambiarAceite();
        carro1.apagar();

        System.out.println("      ");

        carro2.encender();
        carro2.revisarMotor();
        carro2.cambiarAceite();
        carro2.apagar();
    }
}