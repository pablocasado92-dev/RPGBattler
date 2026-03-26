package interfaces;

public interface Bendito extends Curar,Atacar {

    default void proteger(){
        System.out.println("Que la luz te proteja!");
    }
}
