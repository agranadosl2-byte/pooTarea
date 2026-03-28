package Encapsulacion;

public class Rectángulo {

	private double base;
    private double altura;

    public Rectángulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double area() {
        return base * altura;
    }

    public double perimetro() {
        return 2 * (base + altura);
    }
}
