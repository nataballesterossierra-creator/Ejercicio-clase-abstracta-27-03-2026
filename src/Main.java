
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Atleta> lstatletas = new ArrayList<>();


        Boxeador b1 = new Boxeador("Yun", 13, 7, 22, 5);
        Ciclista c1 = new Ciclista("Jose", 25, 4, 3, 46);
        Voleibolista V1 = new Voleibolista("William", 28, 3, 7,4);

        lstatletas.add(b1);
        lstatletas.add(c1);
        lstatletas.add(V1);

        System.out.println("\n Mostrar datos e Informacion de los atletas\n");
        for (Atleta a : lstatletas){
            a.mostrarInfo();
            System.out.println(" Su rendimiento es: "+ a.calcularRendimiento()+ "\n");

            if (a instanceof Evaluable) {
                ((Evaluable) a).clasificarNivel();
                ((Evaluable) a).clasificarBono();
            }
            System.out.println(a.toString()+"\n");

        }

        System.out.println(" ========-=====-======");
        System.out.println("Mejor atleta: \n");
        Atleta m = lstatletas.get(0);
        for (Atleta a : lstatletas){
            if (a.calcularRendimiento()> m.calcularRendimiento()){
                m=a;
            }
        }
        m.mostrarInfo();
        System.out.println("Su Rendimiento fue de: "+ m.calcularRendimiento()+"\n");
        System.out.println(m.toString());





    }
}