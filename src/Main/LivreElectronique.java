package Main;

public class LivreElectronique extends Livre {
	private int tailleEnMo;

	public LivreElectronique(int id, String titre, String auteur, boolean disponible) {
		super(id, titre, auteur, disponible);
		// TODO Auto-generated constructor stub
	}
	
	public int afficherTaille() {
		return tailleEnMo;
	}

	public int getTailleEnMo() {
		return tailleEnMo;
	}

	public void setTailleEnMo(int tailleEnMo) {
		this.tailleEnMo = tailleEnMo;
	}

}
