package personajes;

public abstract class Personaje {

    protected int pv,nivel;
    protected String nombre;
    protected boolean vivo = true;
    
    protected Personaje(int nivel, String nombre){
        this.nivel=nivel;
        this.nombre=nombre;
        this.pv = 100;
    }

    //GETS
    public int getPv(){
        return pv;
    }

    public String getNombre(){
        return nombre;
    }

    public int getNivel(){
        return nivel;
    }

    public abstract void gritoBatalla();

    public boolean estaVivo(){
        return vivo;
    }

    protected void restaVida(int cantidad){
        pv -= cantidad;
        if(pv<=0)
            System.out.println("Estas muerto");
        else
            System.out.println("Daño recibido: " + cantidad + " Vida restante: "+getPv());
    }

    protected void sumaVida(int cantidad){
        if((pv+=cantidad)>100)
            pv=100;
        else
            pv+=cantidad;
    }
}
