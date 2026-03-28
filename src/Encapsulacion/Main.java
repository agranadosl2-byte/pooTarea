package Encapsulacion;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.print("=========================================\n");
		System.out.println("--- Pruebas clase persona ---");
		
		Persona persona1 = new Persona("Alvaro", "Granados", 18);
        Persona persona2 = new Persona("Gaby", "Garcia", 19);
        Persona persona3 = new Persona("Carlos", "Mendez", 22);
        
        persona1.mostrar();
        persona2.mostrar();
        persona3.mostrar();
        System.out.println("=========================================\n");
        System.out.println("--- Pruebas clase rectangulo ---");
        
        Rectángulo rectangulo1 = new Rectángulo(5.0, 10.0);
        Rectángulo rectangulo2 = new Rectángulo(7.0, 8.0);

        double area1 = rectangulo1.area();
        double area2 = rectangulo2.area();

        System.out.println("Rectángulo 1 -> Área: " + area1 + " | Perímetro: " + rectangulo1.perimetro());
        System.out.println("Rectángulo 2 -> Área: " + area2 + " | Perímetro: " + rectangulo2.perimetro());
        System.out.println("-----------------------------------------");

        if (area1 > area2) {
            System.out.println("Resultado: El Rectángulo 1 tiene mayor área.");
        } else if (area2 > area1) {
            System.out.println("Resultado: El Rectángulo 2 tiene mayor área.");
        } else {
            System.out.println("Resultado: Ambos rectángulos tienen la misma área.");
        }
        
        System.out.println("=========================================\n");
        System.out.println("--- Pruebas clase producto ---");
        
        Producto producto1 = new Producto("A001", "Laptop HP", 7500.00);
        Producto producto2 = new Producto("B025", "Mouse Inalámbrico", 150.00);

        System.out.println("--- Antes del descuento ---");
        producto1.mostrar();
        producto2.mostrar();

        System.out.println("\nAplicando 15% de descuento a la Laptop...");
        producto1.aplicarDescuento(15);

        System.out.println("Aplicando 5% de descuento al Mouse...");
        producto2.aplicarDescuento(5);

        System.out.println("\n--- Después del descuento ---");
        producto1.mostrar();
        producto2.mostrar();

        System.out.println("=========================================\n");
		System.out.println("--- Pruebas clase cuenta ---");

		Cuenta miCuenta = new Cuenta("Alvaro", 1000.00);

		System.out.println("--- Estado inicial ---");
		miCuenta.mostrarSaldo();

		System.out.println("\n--- Realizando operaciones ---");
		miCuenta.depositar(500.00);

		miCuenta.retirar(300.00);

		miCuenta.retirar(2000.00);

		System.out.println("\n--- Estado final ---");
		miCuenta.mostrarSaldo();

		System.out.println("=========================================\n");
		System.out.println("--- Pruebas clase cuenta ---");
		
		Libro libro1 = new Libro("El Principito", "Antoine de Saint-Exupéry", 96);
        Libro libro2 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1056);
        Libro libro3 = new Libro("Cien años de soledad", "Gabriel García Márquez", 417);

        libro1.mostrarInfo();
        if (libro1.esLargo()) {
            System.out.println(" -> Es un libro LARGO.");
        } else {
            System.out.println(" -> NO es un libro largo.");
        }

        libro2.mostrarInfo();
        if (libro2.esLargo()) {
            System.out.println(" -> Es un libro LARGO.");
        } else {
            System.out.println(" -> NO es un libro largo.");
        }

        libro3.mostrarInfo();
        if (libro3.esLargo()) {
            System.out.println(" -> Es un libro LARGO.");
        } else {
            System.out.println(" -> NO es un libro largo.");
        }

        System.out.println("=========================================\n");
        System.out.println("--- Pruebas clase calculadora ---");
        Calculadora miCalculadora = new Calculadora();
        
        double num1 = 15.0;
        double num2 = 3.0;
        double numCero = 0.0;

        System.out.println("Operaciones con los números: " + num1 + " y " + num2);
        System.out.println("Suma: " + miCalculadora.sumar(num1, num2));
        System.out.println("Resta: " + miCalculadora.restar(num1, num2));
        System.out.println("Multiplicación: " + miCalculadora.multiplicar(num1, num2));
        System.out.println("División: " + miCalculadora.dividir(num1, num2));

        System.out.println("\n--- Prueba de validación (división entre cero) ---");
        System.out.println("Operación con los números: " + num1 + " y " + numCero);
        
        double resultadoDivision = miCalculadora.dividir(num1, numCero);
        
        System.out.println("=========================================\n");
        System.out.println("--- Pruebas clase fecha ---");
        
        Fecha fecha1 = new Fecha(15, 8, 2024);   
        Fecha fecha2 = new Fecha(35, 1, 2023);  
        Fecha fecha3 = new Fecha(10, 15, 2025);  

        System.out.print("Fecha 1: ");
        fecha1.mostrar();
        System.out.println(fecha1.esValida() ? " -> Es una fecha VÁLIDA." : " -> Es una fecha INVÁLIDA.");

        System.out.print("Fecha 2: ");
        fecha2.mostrar();
        System.out.println(fecha2.esValida() ? " -> Es una fecha VÁLIDA." : " -> Es una fecha INVÁLIDA.");

        System.out.print("Fecha 3: ");
        fecha3.mostrar();
        System.out.println(fecha3.esValida() ? " -> Es una fecha VÁLIDA." : " -> Es una fecha INVÁLIDA.");

        System.out.println("=========================================\n");

	}

}
