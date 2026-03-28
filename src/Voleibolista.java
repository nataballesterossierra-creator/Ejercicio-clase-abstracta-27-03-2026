public class Voleibolista extends Atleta implements Evaluable {

    private int saquesEfectivos;
    private int bloqueos;

    public Voleibolista() {
    }

    public Voleibolista(String nombre, int edad, int horasEntrenadas, int bloqueos, int saquesEfectivos) {
        super(nombre, edad, horasEntrenadas);
        this.bloqueos = bloqueos;
        this.saquesEfectivos = saquesEfectivos;
    }

    public int getBloqueos() {
        return bloqueos;
    }

    public void setBloqueos(int bloqueos) {
        this.bloqueos = bloqueos;
    }

    public int getSaquesEfectivos() {
        return saquesEfectivos;
    }

    public void setSaquesEfectivos(int saquesEfectivos) {
        this.saquesEfectivos = saquesEfectivos;
    }

    @Override
    public String toString() {
        return "Voleibolista= " +
                " Bloqueos: " + bloqueos +
                ", Saques Efectivos: " + saquesEfectivos ;
    }

    @Override
    public double calcularRendimiento() {

        return (saquesEfectivos*2)+(bloqueos*3);
    }

    @Override
    public void clasificarNivel() {
        double rendimiento = calcularRendimiento();
        if (rendimiento < 30){
            System.out.println(" Nivel: Basico ");
        }else if (rendimiento >=30 && rendimiento <= 70){
            System.out.println(" Nivel: Competente ");
        }else {
            System.out.println(" Nivel: Elite ");
        }



    }

    @Override
    public void clasificarBono() {
        double rendimiento = calcularRendimiento();
        if (rendimiento < 30){
            System.out.println("Bono: 50000");
        }else if (rendimiento >=30 && rendimiento <= 70){
            System.out.println(" Bono: 150000");
        }else {
            System.out.println(" Bono: 300000 ");
        }


    }
}
