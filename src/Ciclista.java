public class Ciclista extends Atleta implements Evaluable{

    private double kilometrosRecorridos;
    private int horas;

    public Ciclista() {
    }

    public Ciclista(int edad, int horasEntrenadas, String nombre, int horas, double kilometrosRecorridos) {
        super(edad, horasEntrenadas, nombre);
        this.horas = horas;
        this.kilometrosRecorridos = kilometrosRecorridos;
    }

    @Override
    public void calcularRendimiento() {

    }

    @Override
    public void clasificarNivel() {

    }

    @Override
    public void clasificarBono() {

    }
}
