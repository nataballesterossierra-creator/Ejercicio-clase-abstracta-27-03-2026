public abstract class Atleta {

    protected String Nombre;
    protected int Edad;
    protected int horasEntrenadas;

    public Atleta() {
    }

    public Atleta(int edad, int horasEntrenadas, String nombre) {
        Edad = edad;
        this.horasEntrenadas = horasEntrenadas;
        Nombre = nombre;
    }

    public void mostrarInfo(){

        System.out.println("Nombre: "+ Nombre);
        System.out.println("Edad: "+ Edad);
        System.out.println("Horas Entrenadas: "+ horasEntrenadas);

    }

    public abstract void calcularRendimiento();
}
