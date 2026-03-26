
import personajes.*;

public class Main {
        public static void main(String[] args) {
            Guerrero g1 = new Guerrero(5, "Garrosh");
            Mago m1 = new Mago(6, "Jaina");
            Paladin p1 = new Paladin(6, "Uther");

            Personaje[] batallon = {g1,m1,p1};

            for (Personaje pj : batallon) {
                pj.gritoBatalla();
                
            }

            g1.ataque(m1);
            
        
    }

}
