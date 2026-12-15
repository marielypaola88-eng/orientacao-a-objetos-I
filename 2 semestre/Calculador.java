public class Calculador {
    public static void main(String[] args) {
        Quadrado q = new Quadrado();
        Retangulo r = new Retangulo();
        Circulo c = new Circulo();

        System.out.println("Area do quadrado: " + q.calcularArea());
        System.out.println("Area do retangulo: " + r.calcularArea());
        System.out.println("Area do circulo: " + c.calcularArea());
    }
    
}
