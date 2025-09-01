public class personaje {
   
    private String nombre;
    private String rol;
    private String elemento;
    private String debilidad;

    private int vida;
    private int ataque;
    private int defensa;
    private int poder;

    private double probCritico;   
    private double danioCritico;  

   
    public personaje(String nombre, String rol, String elemento, String debilidad,
                     int vida, int ataque, int defensa, int poder,
                     double probCritico, double danioCritico) {
        this.nombre = nombre;
        this.rol = rol;
        this.elemento = elemento;
        this.debilidad = debilidad;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.poder = poder;
        this.probCritico = probCritico;
        this.danioCritico = danioCritico;
    }

   
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
    public String getElemento() { return elemento; }
    public String getDebilidad() { return debilidad; }
    public int getVida() { return vida; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public int getPoder() { return poder; }
    public double getProbCritico() { return probCritico; }
    public double getDanioCritico() { return danioCritico; }

    public void mostrarInfo() {
        System.out.println("=== " + nombre + " ===");
        System.out.println("Rol: " + rol);
        System.out.println("Elemento: " + elemento + " | Debilidad: " + debilidad);
        System.out.println("Vida: " + vida + " | Ataque: " + ataque + " | Defensa: " + defensa + " | Poder: " + poder);
        System.out.println("Crítico: " + (probCritico * 100) + "% | Daño crítico x" + danioCritico);
        System.out.println();
    }
}
