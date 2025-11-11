package Main;

public class LivrePapier extends Livre {
	
	private int nombreDePages;

	public LivrePapier(int id, String titre, String auteur, boolean disponible) {
		super(id, titre, auteur, disponible);
		// TODO Auto-generated constructor stub
	}
	
	public int afficherNombreDePages() {
		return nombreDePages;
	}

	public int getNombreDePages() {
		return nombreDePages;
	}

	public void setNombreDePages(int nombreDePages) {
		this.nombreDePages = nombreDePages;
	}

}
