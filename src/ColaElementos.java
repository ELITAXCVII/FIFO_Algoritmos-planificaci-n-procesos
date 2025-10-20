//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.LinkedList;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ColaAutos {
    public static void main(String[] args) {

        Trabajo a = new Trabajo(3,2, 10);
        Trabajo b= new Trabajo(1,4,13);
        Trabajo c = new Trabajo(3, 0, 3);
        Trabajo d = new Trabajo(4,1, 7);
        Trabajo e = new Trabajo(2,3,12);

        Queue<Trabajo>trabajoQueue =new LinkedList<>();
        trabajoQueue.offer(c);
        trabajoQueue.offer(d);
        trabajoQueue.offer(a);
        trabajoQueue.offer(e);
        trabajoQueue.offer(b);
        public ColaAutos

        System.out.printf("Cola de trabajo: " + trabajoQueue);

        public int tiempoEspera(int rafaga){
            for(Trabajo cola:trabajoQueue){

            }
        }


    }
}