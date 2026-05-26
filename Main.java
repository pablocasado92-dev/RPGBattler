
import java.util.ArrayList;
import java.util.List;

import personajes.*;

public class Main {
        public static void main(String[] args) {
            Guerrero g1 = new Guerrero(5, "Garrosh");
            Mago m1 = new Mago(6, "Jaina");
            Paladin p1 = new Paladin(6, "Uther");

            //Personaje[] batallon = {g1,m1,p1};
            List<Personaje> batallon = new ArrayList<>();
            batallon.add(g1);
            batallon.add(p1);
            batallon.add(m1);

            for (Personaje pj : batallon) {
                pj.gritoBatalla();
                pj.mostrarInfo();
                System.out.println();
            }

            g1.ataque(m1);
            m1.ataque(g1);
            g1.ataque(m1);
            p1.cura(m1);
            
            
        
    }

}
