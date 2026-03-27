package personajes;

import interfaces.Atacar;

public class Mago extends Personaje implements Atacar{

     public Mago(int nivel,String nombre){
        super(nivel,nombre);
    }

    @Override
    public void gritoBatalla(){
        System.out.println("Fuego y destrucción!");
    }

    @Override
    public void ataque(Personaje objetivo){
        notificarAtaque(objetivo);
        int dmg;
        if (nivel > 5) 
            dmg = 30;
        else
            dmg = 10;
        objetivo.restaVida(dmg);
    }

}
