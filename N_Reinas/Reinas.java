

public class Reinas {

    /*
     Poner n reinas en un tablero de ajedrez de n*n sin que se amenazen
     */
    public static void main(String[] args) {
        
        int[][] tablero;
    
        tablero = craftearTablero(4);
        
        
        tablero = BacktrackingReinas(tablero, 0, 0);

        mostrarTablero(tablero);
}

    public static int[][] craftearTablero (int n){
        int[][] tablero = new int[n][n];

        return tablero;
    }

    






    public static int[][] BacktrackingReinas(int [][] tablero, int _fila, int columna){

            if (columna>=tablero.length) {
                System.out.println("Troleador cara");
                _fila=_fila-1;
                return BacktrackingReinas(tablero, _fila, 0);
            }
    
        
        for (int fila=_fila; fila<tablero.length; fila++){

            System.out.println("fila"+ fila);
           
           
            
                if (esSeguro(tablero, fila, columna)) {
                    tablero[fila][columna]= 1;   
                    mostrarTablero(tablero);       
                } else {
                    return BacktrackingReinas(tablero, fila, columna+1);
                }}

                
            
                return tablero;
            
            
        }
        

    public static boolean esSeguro(int[][] tablero, int fila, int columna){
    /*
     Casilla que chequea si es seguro para colocar reina en cierta casilla
     - No chequea filas ya que hay como maximo una reina por fila
     - Chequea las diagonales para arriba porque el tablero se llena de abajo para arriba
     */

        int n = tablero.length;
    // 1. Revisar la columna hacia arriba
    for (int i = 0; i < fila; i++) {
        if (tablero[i][columna] == 1) {
            return false;
        }
    }

    // 2. Revisar fila
    for (int i=0; i<tablero.length; i++){
        if(tablero[fila][i] == 1) {
            return false;
        }
    }

    // 3. Revisar diagonal superior izquierda
    for (int i = fila, j = columna; i >= 0 && j >= 0; i--, j--) {
        
        if (tablero[i][j] == 1) {
            return false;
        }
    }

    // 4. Revisar diagonal superior derecha
    for (int i = fila, j = columna; i >= 0 && j < n; i--, j++) {
        if (tablero[i][j] == 1) {
            return false;
        }
    }

    // Si pasó todas las pruebas es seguro
    return true;
}
    

    public static void mostrarTablero(int[][] tablero){
           for (int[] fila : tablero) {
            System.out.println("\n");
            for (int elemento : fila) {
                System.out.print(elemento + " ");
                
            }

        }
    }

}