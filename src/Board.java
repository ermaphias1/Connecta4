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
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    }

