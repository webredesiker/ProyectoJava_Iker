import java.util.Scanner;

public class PrincipalMonedero {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		boolean salir = false;
		int opcion;

		// Declaración de los objetos monedero
		// monedero2 se usa para la ampliación del case 5
		Monedero monedero1, monedero2;

		// Petición de datos al usuario
		System.out.println("Introduce la cantidad de dinero para el monedero:");
		double saldoInicial = scanner.nextDouble();
		monedero1 = new Monedero(saldoInicial);

		while (!salir) {
			System.out.println("1. Pagar");
			System.out.println("2. Meter dinero");
			System.out.println("3. Contar dinero");
			System.out.println("4. Vaciar monedero");
			System.out.println("5. Transferir dinero");
			System.out.println("6. Salir");

			System.out.println("Escribe una de las opciones");
			opcion = scanner.nextInt();

			switch (opcion) {
			case 1:
				// 1. Pagar
				scanner.nextLine();// Vaciar buffer de teclado
				System.out.print("Introduce el artículo a comprar: ");
				String articulo = scanner.nextLine();
				System.out.print("Introduce el precio del artículo: ");
				double precio = scanner.nextDouble();

				if (precio > 0) {// Validación opcional
					if (monedero1.sacarDinero(precio)) {
						System.out.println("Has comprado " + articulo + " por valor de " + precio + "€");
					} else {
						System.out.println("Lo siento, no hay dinero suficiente.");
					}
				} else {
					System.out.println("El precio del artículo debe ser positivo.");
				}
				break;
			case 2:
				// 2. Meter dinero
				System.out.print("Introduce la cantidad de dinero a ingresar: ");
				double cantidad = scanner.nextDouble();

				if (cantidad > 0) {// Validación opcional
					monedero1.meterDinero(cantidad);
				} else {
					System.out.println("La cantidad a introducir debe ser positiva.");
				}
				break;
			case 3:
				// 3. Contar dinero
				 System.out.println("En el monedero hay un total de " + monedero1.consultarSaldo() + "€");break;
			case 4:
				// 4. Vaciar monedero
				monedero1.vaciar();
				System.out.println("Monedero vacío");
				break;
			case 5:
				// 5. Hacer transferencia
				//Creamos el monedero2 con un saldo inicial de 0€
				//También podríamos haber preguntado el saldo al usuario
				monedero2=new Monedero(0);
				System.out.print("¿Qué cantidad de dinero quieres pasar del monedero1 al monedero2? ");
				cantidad=scanner.nextDouble();
				if(monedero1.transferencia(monedero2, cantidad)) {
					System.out.println("Transferencia realizada");
					System.out.println("Saldo del monedero 1: "+monedero1.consultarSaldo());
					System.out.println("Saldo del monedero 2: "+monedero2.consultarSaldo());
				}else {
					System.out.println("No se ha hecho la transferencia. Saldo insuficiente en monedero 1");
				}
				break;
			case 6:
				// Salir
				salir = true;
				break;
			default:
				System.out.println("Opción incorrecta");
			}
		}
	}

}
