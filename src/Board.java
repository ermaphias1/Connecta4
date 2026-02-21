public class Board {
    private final int filas=6;
    private final int columnas=7;
    private String [][] matriz=new String[filas][columnas];

    String simbolo="-";

    public Board(){
        for (int i = 0; i <filas ; i++) {
            for (int j = 0; j <columnas ; j++) {
                this.matriz[i][j]=simbolo;
            }
        }

    }

    public void printBoard(){
        for (int i = 0; i <filas ; i++) {
            for (int j = 0; j <columnas ; j++) {
                System.out.print(this.matriz[i][j]);
            }
            System.out.println();
        }
    }

    public boolean dropToken(int columna, Player jugador){
        String simboloJugador=jugador.getFicha();
          if(columna<columnas){
            for (int i = filas-1; i>0 ; i--) {
                if(this.matriz[i][columna].equals("-")) {
                    this.matriz[i][columna] = simboloJugador;
                    return true;
                }
                }
            }
        return false;
    }

        public void clearScreen() {
        for (int i = 0; i < 10; i++) {
            System.out.println();
        }
    }

     public boolean checkHorizontal(){
         boolean ganado=false;
         int contador=0;
         for (int i = 0; i <filas && !ganado; i++) {
             for (int j = 0; j <columnas  && !ganado; j++) {
                 if(matriz[i][j].equals("@")){
                     int k=j;
                     while (k<columnas &&  "@".equals(matriz[i][k])) {
                         contador++;
                         if (contador==3){
                             ganado=true;
                             return ganado;
                         }
                         //j=k;
                         k++;
                     }
                     contador=0;
                 }
             }
         }
           return ganado;
            }


    public boolean checkVertical(){
        boolean ganado=false;
        int contador=0;
        for (int i = 0; i <filas && !ganado; i++) {
            for (int j = 0; j <columnas  && !ganado; j++) {
                if(matriz[i][j].equals("@")){
                    int k=i;
                    while (k<filas &&  "@".equals(matriz[k][j])) {
                        contador++;
                        if (contador==3){
                            ganado=true;
                            return ganado;
                        }
                        //i=k;
                        k++;
                    }
                    contador=0;
                }
            }
        }
        return ganado;
    }

    public boolean checkOblicuo(){
        boolean ganado=false;
        int contador=1;
        for (int i = 0; i <filas && !ganado; i++) {
            for (int j = 0; j <columnas  && !ganado; j++) {
                if(matriz[i][j].equals("@")){
                    int k=i;
                    int l=j;
                    while (k<filas-1 && l<columnas-1 &&  "@".equals(matriz[k+1][l+1])) {
                        contador++;
                        if (contador==3){
                            ganado=true;
                            return ganado;
                        }

                        l++;
                        k++;
                    }
                    contador=1;
                }
            }
        }
        return ganado;
    }

    }

