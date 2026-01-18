public class Principal {

	public static void mostrar_solución(int[]vector) {
	
		for (int i=0;i<vector.length;i++) {
			System.out.print(vector[i]+ " ");
		}
	}

    public static int[]generar_vector(int tamaño) {
    	
    	int[]vector= new int[tamaño];
    	
    	for (int i=0;i<tamaño;i++) {
    		vector[i]= (int)(Math.random()*100);
    	}
    	
    	return vector;
    }
    public static void main(String[] args) {
    	int tamaño=10;
    	int[]vector= generar_vector(tamaño);
    	AscensoColinas ascenso= new AscensoColinas();
		EnfriamientoSimulado enfriamiento= new EnfriamientoSimulado();

    	mostrar_solución(vector);
		System.out.println("\nValor final por ascenso de colinas: "+ ascenso.ascenso_colinas(vector));
		System.out.println("\nValor final por enfriamiento simulado: "+ enfriamiento.enfriamiento_simulado(vector));
		
    }    

}
