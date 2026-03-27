public class Boxeador extends Atleta implements Evaluable{

    private int golpesAcertados;
    private int peleasGanadas;

    public Boxeador() {
    }

    public Boxeador(int edad, int horasEntrenadas, String nombre, int golpesAcertados, int peleasGanadas) {
        super(edad, horasEntrenadas, nombre);
        this.golpesAcertados = golpesAcertados;
        this.peleasGanadas = peleasGanadas;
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
