package personajes;

import interfaces.Bendito;

public class Paladin extends Personaje implements Bendito {

   private final int DMG_PALA = 10;
   private final int CURA_PALA = 20;

    public Paladin(int nivel,String nombre){
        super(nivel,nombre);
    }

    @Override
    public void gritoBatalla(){
        System.out.println("La luz me guia!");
    }

    @Override
    public void ataque(Personaje objetivo){
        notificarAtaque(objetivo);
        objetivo.restaVida(DMG_PALA);
    }

    @Override
    public void cura(Personaje objetivo){
        notificarCura(objetivo);
        objetivo.sumaVida(CURA_PALA);
    }

}
