public class Player {
    private String nombre;
    private String ficha;

    public Player (String nombre, String ficha){
        this.nombre=nombre;
        this.ficha=ficha;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFicha() {
        return ficha;
    }
}