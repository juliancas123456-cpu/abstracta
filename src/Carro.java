class Carro extends Vehiculo implements Mantenimiento {

    public Carro(String marca, int año) {
        super(marca, año);
    }

    @Override
    void encender() {
        System.out.println(marca + " está encendiendo...");
    }

    @Override
    public void revisarMotor() {
        System.out.println("Revisando el motor del " + marca + ".");
    }

    @Override
    public void cambiarAceite() {
        System.out.println("Cambiando el aceite del " + marca+".");
    }
}
