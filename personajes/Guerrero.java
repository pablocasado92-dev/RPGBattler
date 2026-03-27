package personajes;
import interfaces.Atacar;

public class Guerrero extends Personaje implements Atacar{
    private final int DMG_GUERRERO = 20;

    public Guerrero(int nivel,String nombre){
        super(nivel,nombre);
    }

   

    @Override
    public void gritoBatalla(){
        System.out.println("Por la horda!");
    }
    @Override
    public void ataque(Personaje objetivo){
        notificarAtaque(objetivo);
        objetivo.restaVida(DMG_GUERRERO);
        
        
    }


}
