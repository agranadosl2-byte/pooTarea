package Encapsulacion;

public class Fecha {

	private int dia;
    private int mes;
    private int anio;

    // Constructor
    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public boolean esValida() {
        boolean diaValido = (dia >= 1 && dia <= 31);
        boolean mesValido = (mes >= 1 && mes <= 12);
        
        return diaValido && mesValido;
    }

    public void mostrar() {
        System.out.print(dia + "/" + mes + "/" + anio);
    }
}
