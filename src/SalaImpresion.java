
public class SalaImpresion {
	private final int CAPACIDAD_TOTAL = 3;
	private int impresorasEnUso = 0;
	private int profesoresEsperando = 0;
	
	public synchronized void solicitarImpresora (boolean esProfesor) {
		if (esProfesor == true) {
			profesoresEsperando++;
			while (impresorasEnUso == CAPACIDAD_TOTAL) {
				try {
					wait();
				} catch (InterruptedException e) {
					
				}
			}
			
			impresorasEnUso++;
		}
		
		if (esProfesor == false) {
			while (impresorasEnUso == CAPACIDAD_TOTAL || profesoresEsperando > 0) {
				try {
					wait();
				} catch (InterruptedException e) {
					
				}
			}
			
			impresorasEnUso++;
		}
	}
	
	public synchronized void liberarImpresora () {
		impresorasEnUso--;
		notifyAll();
	}
	
	public void imprimir () {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			
		}
	}

}
