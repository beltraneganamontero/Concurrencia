
public class Estudiante extends Thread {

	private SalaImpresion sala;

	public Estudiante(SalaImpresion sala) {
		super();
		this.sala = sala;
	}
	
	public void run () {
		boolean esProfesor = false;
		sala.solicitarImpresora(esProfesor);
		sala.imprimir();
		sala.liberarImpresora();
	}
}
