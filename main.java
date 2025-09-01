public class main {
    public static void main(String[] args) {
        
        personaje mago = new personaje(
                "Kitsuné", "Mago", "Fuego", "Agua",
                1200, 90, 40, 160,
                0.25, 1.8
        );

        personaje tanque = new personaje(
                "black", "Tanque", "Hielo", "Fuego",
                2000, 70, 120, 60,
                0.10, 1.5
        );

       
        mago.mostrarInfo();
        tanque.mostrarInfo();
    }
}
