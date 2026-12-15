public class Circulo implements FormaGeometrica {
    
    public float raio = 3;

    public float getRaio() {
        return raio;
    }

    public void setRaio(float raio) {
        this.raio = raio;
    }
    
    @Override
    public float calcularArea() {
        return (float) (Math.PI * raio * raio);
    }
}
