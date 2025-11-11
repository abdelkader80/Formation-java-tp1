package Main;

public class MainTpClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Livre livre1=new Livre(1,"El Sod","Massaadi",true);
		livre1.emprunter();
		System.out.println(livre1.toString());

	}

}
