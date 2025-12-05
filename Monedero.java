public class Producto {
	//1.Atributo
	private double dinero;

	//2.Constructor con parámetros
	public Monedero(double dinero) {
		this.dinero = dinero;
	}
	
	//3.Métodos
	
	//Recibe un double con la cantidad de dinero a ingresar
	//No devuelve nada porque SIEMPRE se va a ingresar el dinero
	public void meterDinero(double dinero) {
		this.dinero+=dinero;
	}
	
	//Recibe un double con la cantidad de dinero a retirar
	//Devuelve boolean porque NO SIEMPRE se va a retirar el dinero
	public boolean sacarDinero(double dinero) {
		if(this.dinero>=dinero) {
			this.dinero-=dinero;
			return true;
		}
		//Se puede eliminar el else porque si la ejecución
		//ha llegado hasta aquí, significa que no se ha ejecutado
		//el return true y no se ha podido sacar el dinero del monedero
		return false;
	}
	
	//Devuelve un double con el saldo actual
	//No necesita parámetros para hacer esa tarea
	public double consultarSaldo() {
		return dinero;
	}
	
	//Recibe como parámetro el otro monedero al que se va a transferir el dinero
	//y la cantidad de dinero que se va a transferir
	public boolean transferencia(Monedero otroMonedero, double dinero) {
//		//SOLUCIÓN 1. Usando IF para las comprobaciones
//		//Comprobación de que se puede hacer la transferencia
//		if(this.dinero>=dinero) {
//			this.dinero-=dinero;
//			otroMonedero.dinero+=dinero;
//			return true;
//		}else {
//			return false;
//		}
		
		//SOLUCIÓN 2. Usando los métodos de la clase Monedero
		if(this.sacarDinero(dinero)) {
			otroMonedero.meterDinero(dinero);
			return true;
		}
		return false; //O también else{return false;}
	}
	
	//Método para vaciar el monedero
	public void vaciar() {
		dinero=0;
	}
}
