public class Retangulo implements FormaGeometrica {
    
    public float base = 15f;
    public float altura = 7f;

    public float getBase() {
        return base;
    }

    public void setBase(float base) {
        this.base = base;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    @Override
    public float calcularArea() {
        return base * altura;
    }
}
