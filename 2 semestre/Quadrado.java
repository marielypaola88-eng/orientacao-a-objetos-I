public class Quadrado implements FormaGeometrica {
    public float lado = 5f;

    public float getLado() {
        return lado;
    }
    
    public void setLado(float lado) {
        this.lado = lado;
    }

    @Override
    public float calcularArea() {
        return lado * lado;
    }
}
