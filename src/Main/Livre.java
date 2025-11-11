package Main;

public class Livre {
	private int Id;
	private String titre;
	private String auteur;
	private boolean disponible=true;
	public void emprunter() {
		disponible=false;
		
	}
	public Livre(int id, String titre, String auteur, boolean disponible) {
		super();
		Id = id;
		this.titre = titre;
		this.auteur = auteur;
		this.disponible = disponible;
	}
	public void retourner() {
		disponible=false;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getAuteur() {
		return auteur;
	}
	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}
	public boolean isDisponible() {
		return disponible;
	}
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	public String toString() {
		return ("Titre :"+titre+" \nAuteur :"+auteur +"\nDisponibilité :" +disponible);
	}

}
