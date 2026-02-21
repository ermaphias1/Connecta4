import java.util.Scanner;

public class Connecta4 {
    public static void main(String[] args) {

        int numero;
        Scanner scan = new Scanner(System.in);
        Board tabla = new Board();
        Player unjugador = new Player("Pedro","@");
        Player segundojugador=new Player("Miguel","+");
        Player jugadorActual = unjugador;
        while(true){
            if (tabla.checkHorizontal() || tabla.checkVertical()){
                System.out.println("Has acabado el juego");
                break;
            }

            tabla.clearScreen();
            tabla.printBoard();
            System.out.println("Introduce un numero");
            numero=scan.nextInt()-1;
            if(tabla.dropToken(numero, jugadorActual)){
                if (jugadorActual==unjugador){
                    jugadorActual=segundojugador;

                }else {
                    jugadorActual=unjugador;
                }

                }

                }
            }






        }

