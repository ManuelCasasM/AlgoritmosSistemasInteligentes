public class EnfriamientoSimulado {

    private Sorteo sorteo = new Sorteo();

    private int funcion_temperatura(int T){
        int temperatura = (int) Math.round(T * Math.random()); //La temperatura se reduce aleatoriamente con valores entre 0 y 1
        return temperatura;
    }

    private  int mejor (int actual, int candidato){
        if (candidato > actual){
            return candidato;
        } else {
            return actual;
        }
    }
    public int enfriamiento_simulado(int[] solucion){
        int id_actual=0; //contador de posiciones y valor de T
        int solucion_actual = solucion[id_actual]; //Solucion actual= Solucion inicial
        int solucion_mejor=0;
        int diferencia;
        int solucion_candidata;
       int t=100; //Temperatura inicial
       while (t>0 && id_actual < solucion.length - 1){ //Mientras la temperatura sea mayor que 0 y queden soluciones
        solucion_candidata = solucion[id_actual + 1]; //Solucion candidata= siguiente solucion
        diferencia = solucion_candidata - solucion_actual;//Diferencia de valores
        if (diferencia >= 0 || sorteo.sorteo(t, diferencia)){ //Si mejora o ganamos el sorteo
            solucion_mejor = mejor(solucion_actual, solucion_candidata); //Actualizamos la mejor solucion
            solucion_actual = solucion_candidata; //La nueva solucion actual es la candidata
        }
        id_actual++; //incementamos contador y T
        t=funcion_temperatura(t);
       }     
        return solucion_mejor;
    }
}
