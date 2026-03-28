package Encapsulacion;

public class Producto {

	private String codigo;
    private String nombre;
    private double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double cantidadDescuento = precio * (porcentaje / 100);
            precio = precio - cantidadDescuento; 
        } else {
            System.out.println("Porcentaje de descuento no válido para " + nombre);
        }
    }

    public void mostrar() {
        System.out.println("Código: " + codigo + " | Nombre: " + nombre + " | Precio: Q" + precio);
    }
}
