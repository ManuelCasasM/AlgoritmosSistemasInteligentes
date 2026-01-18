public class AscensoColinas {

    private Sorteo sorteo = new Sorteo();

    public int ascenso_colinas(int[] solucion){
        int id_actual=0; //contador de posiciones y valor de T
        int solucion_actual = solucion[id_actual]; //Solucion actual= Solucion inicial
        int diferencia;
        int solucion_candidata;
        do { 
            solucion_candidata = solucion[id_actual + 1]; //Solucion candidata= siguiente solucion
            diferencia = solucion_candidata - solucion_actual;//Diferencia de valores
            if (diferencia >= 0){
                solucion_actual = solucion_candidata;
            }
            id_actual++; //incementamos contador y T
            
        } while ((id_actual < solucion.length - 1) &&((diferencia < 0)||sorteo.sorteo(id_actual, diferencia))); 
        //mientras tengamos soluciones, mejoremos o ganemos el sorteo
        return solucion_actual;
    }

}
