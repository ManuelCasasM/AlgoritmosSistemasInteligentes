public class Sorteo {
    private double generar_papeletas(int t, int diferencia) {
        double papeletas = Math.pow(Math.E, -(diferencia/t));
        return papeletas;   
    }

    public boolean sorteo(int t, int diferencia) {
        double papeletas = generar_papeletas(t, diferencia);
        double loteria = Math.random();
        return loteria <= papeletas;
    }
}
