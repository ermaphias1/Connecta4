import java.util.Scanner;
public class Game {
    public Board tablero;
    Player jugador1;
    Player jugador2;
    int turno=0;
    public Game(Player jugador1, Player jugador2, Board tablero){
       this.jugador1=jugador1;
       this.jugador2=jugador2;
       this.tablero=tablero;
    }
    public void start(){
        System.out.println("Introduce un numero");
        Scanner scan = new Scanner(System.in);
        int numero = scan.nextInt();
        Board tabla=new Board();
        tabla.printBoard();

        /*while(true){
            if (turno%2==0){
                tabla.dropToken(numero);
            }else {
                tabla.dropToken(numero);

            }
        }*/

    }
}