public class Ciclista extends Atleta implements Evaluable{

    private double kilometrosRecorridos;
    private int horas;

    public Ciclista() {
    }

    public Ciclista(String nombre, int edad, int horasEntrenadas, int horas, double kilometrosRecorridos) {
        super(nombre, edad, horasEntrenadas);
        this.horas = horas;
        this.kilometrosRecorridos = kilometrosRecorridos;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public double getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    public void setKilometrosRecorridos(double kilometrosRecorridos) {
        this.kilometrosRecorridos = kilometrosRecorridos;
    }

    @Override
    public String toString() {
        return "Ciclista= " +
                " Horas: " + horas +
                ", Kilometros Recorridos: " + kilometrosRecorridos ;
    }

    @Override
    public double calcularRendimiento() {
        return kilometrosRecorridos/ horas;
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
