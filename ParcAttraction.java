package exam2014;

public class ParcAttraction {
	private String nom;
	private int taille;
	Attraction[]tab;
	public int nbAt=0;
	public ParcAttraction(String nom,int taille){
		this.nom=nom;
		this.taille=taille;
		tab=new Attraction[taille];
		
	}
	public void ajouteAttraction(Attraction a){
		if(nbAt<taille) {
			tab[nbAt]=a;
			nbAt++;
		}
		else {
			System.out.println("tableau est pleine");
		}
	}
	public double getRecette() {
		double tot=0;
		for(int i=0;i<nbAt;i++) {
			tot+=tab[i].getRecette();			
		}
		return tot;
	}
	public void affiche() {
		System.out.println("le nom de par est: "+nom);
		for(int i=0;i<nbAt;i++) {
			
			System.out.println("le nom de attraction: "+tab[i].getNom()+
					"la condition d'acces est "+tab[i].getCondition()+
					" la recette est "+tab[i].getRecette());
		}
	}
	

}
