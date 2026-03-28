public class Boxeador extends Atleta implements Evaluable{

    private int golpesAcertados;
    private int peleasGanadas;

    public Boxeador() {
    }

    public Boxeador(String nombre, int edad, int horasEntrenadas, int golpesAcertados, int peleasGanadas) {
        super(nombre, edad, horasEntrenadas);
        this.golpesAcertados = golpesAcertados;
        this.peleasGanadas = peleasGanadas;
    }

    public int getGolpesAcertados() {
        return golpesAcertados;
    }

    public void setGolpesAcertados(int golpesAcertados) {
        this.golpesAcertados = golpesAcertados;
    }

    public int getPeleasGanadas() {
        return peleasGanadas;
    }

    public void setPeleasGanadas(int peleasGanadas) {
        this.peleasGanadas = peleasGanadas;
    }

    @Override
    public String toString() {
        return "Boxeador= " +
                " Golpes Acertados: " + golpesAcertados +
                ", Peleas Ganadas: " + peleasGanadas ;
    }

    @Override
    public double calcularRendimiento() {
        return (golpesAcertados * 0.5) + (peleasGanadas * 10);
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
