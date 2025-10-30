abstract class Vehiculo {
    protected String marca;
    protected int año;

    public Vehiculo(String marca, int año) {
        this.marca = marca;
        this.año = año;
    }

    abstract void encender();
    public void apagar() {
        System.out.println(marca + " del año " + año + " se ha apagado.");
    }
}
