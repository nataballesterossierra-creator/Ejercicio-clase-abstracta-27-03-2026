public class Voleibolista extends Atleta implements Evaluable {

    private int saquesEfectivos;
    private int bloqueos;

    public Voleibolista() {
    }

    public Voleibolista(int edad, int horasEntrenadas, String nombre, int bloqueos, int saquesEfectivos) {
        super(edad, horasEntrenadas, nombre);
        this.bloqueos = bloqueos;
        this.saquesEfectivos = saquesEfectivos;
    }

    @Override
    public void calcularRendimiento() {
        double rendimiento = (saquesEfectivos*2)+(bloqueos*3);
        System.out.println("El rendimiento fue "+ rendimiento);

    }

    @Override
    public void clasificarNivel() {
        if (30 > calcularRendimiento()) {


        }


    }

    @Override
    public void clasificarBono() {

    }
}
