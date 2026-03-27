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
            System.out.println("Daño recibido: " + cantidad +" // "+ "Vida restante de " +this.getNombre() +" "+ getPv()+"/100");
    }

    protected void sumaVida(int cantidad){
        System.out.print("PV restaurados "+cantidad);
        if((pv+cantidad)>100)
           this.pv=100;
        else
           this.pv+=cantidad;
        System.out.println(" // Vida restante de "+this.getNombre() +" "+ getPv()+"/100");
    }

    public void notificarAtaque(Personaje objetivo){
        System.out.println(this.getNombre()+" ataca a "+objetivo.getNombre());
    }
    public void notificarCura(Personaje objetivo){
        System.out.println(this.getNombre()+" cura a "+objetivo.getNombre());
    }

    public void mostrarInfo(){
        System.out.println("Nombre pj: "+ this.nombre);
        System.out.println("Nivel: "+ this.nivel);
        System.out.println("PV: "+this.pv+"/100");
    }
}
