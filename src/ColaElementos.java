//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ColaElementos {
    public static void main(String[] args) {

        Trabajo a = new Trabajo(3,2, 10);
        Trabajo b= new Trabajo(1,4,13);
        Trabajo c = new Trabajo(3, 0, 3);
        Trabajo d = new Trabajo(4,1, 7);
        Trabajo e = new Trabajo(2,3,12);

        List<Trabajo> trabajo = Arrays.asList(c,d,a,e,b);


        System.out.println("Orden SJF según diagrama: " + trabajo);

        float tiempoActual = 0;
        float totalEspera = 0;
        float totalRetorno = 0;

        for (Trabajo t : trabajo) {
            float espera = tiempoActual - t.getTiempo();
            float retorno = tiempoActual + t.getRafaga();

            System.out.println(t + " = Espera: " + espera + " ut, Retorno: " + retorno + " ut");

            totalEspera += espera;
            totalRetorno += retorno;
            tiempoActual += t.getRafaga();
        }

        System.out.println("\nTiempo medio de espera: " + (totalEspera / 5) + " ut");
        System.out.println("Tiempo medio de retorno: " + (totalRetorno / 5) + " ut");

    }
}