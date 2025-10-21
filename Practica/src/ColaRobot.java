import java.util.LinkedList;
import java.util.Queue;

public class ColaRobot {

    Queue<Robot> cola;

    public ColaRobot () {
        cola = new LinkedList<>();
        encolar();
    }

    public void encolar () {
        if (cola.isEmpty()) {
            Robot r1 =  new Robot();
            Robot r2 = new Robot(16,"Robot2","Decepticon",140,"Velocidad");
            Robot r3 = new Robot(17,"Robot3","AutoBot",130,"Velocidad");
            /*Robot r4 = new Robot(18,"Robot4","Decepticon",120,"Volar");
            Robot r5 = new Robot(19,"Robot5","AutoBot",115,"Velocidad");*/

            cola.add(r1);
            cola.add(r2);
            cola.add(r3);
            /*cola.add(r4);
            cola.add(r5);*/
        }
    }

    public void ataque (){
        for (Robot r : cola){
            if (r.getFaccion() == "AutoBot"){
                r.setPoder((int) (r.getPoder()*0.25));
            } else if (r.getFaccion() == "Decepticon"){
                r.setPoder((int) (r.getPoder()*0.10));
            }
        }
    }

    public String colaNueva(String funcion) {
        StringBuilder sb = new StringBuilder();

        for (Robot r : cola) {

            if (r.getFuncion().equals(funcion)) {
                sb.append(r.toString()).append("\n");
            }

        }
        return sb.toString();
    }
}
