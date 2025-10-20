public class Trabajo {
    private int rafaga;
    private int tiempo;
    private int tiempoSalida;

    public Trabajo(int rafaga, int tiempo, int tiempoSalida) {
        this.rafaga = rafaga;
        this.tiempo = tiempo;
        this.tiempoSalida = tiempoSalida;
    }

    public int getRafaga() {
        return rafaga;
    }

    public void setRafaga(int rafaga) {
        this.rafaga = rafaga;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public int getTiempoSalida() {
        return tiempoSalida;
    }

    public void setTiempoSalida(int tiempoSalida) {
        this.tiempoSalida = tiempoSalida;
    }

    @Override
    public String toString() {
        return "Trabajo(rafaga=" + rafaga + ", llegada=" + tiempo+ ")";
    }
}
