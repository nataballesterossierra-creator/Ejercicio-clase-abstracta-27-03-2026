public abstract class Atleta {

    protected String Nombre;
    protected int Edad;
    protected int horasEntrenadas;

    public Atleta() {
    }

    public Atleta(String nombre, int edad, int horasEntrenadas) {
        Nombre = nombre;
        Edad = edad;
        this.horasEntrenadas = horasEntrenadas;

    }

    public void mostrarInfo(){

        System.out.println("Nombre: "+ Nombre);
        System.out.println("Edad: "+ Edad);
        System.out.println("Horas Entrenadas: "+ horasEntrenadas);

    }

    public abstract double calcularRendimiento();
}
