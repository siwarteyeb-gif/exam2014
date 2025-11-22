package exam2014;

public class Attraction {
	private String nom;
	private double cout;
	private ConditionAge condition;
	private int nbp=0;
	private double recette;
	public Attraction (String nom,double cout,ConditionAge condition,int nbp,double recette) {
		this.nom=nom;
		this.cout=cout;
		this.condition=condition;
		this.nbp=nbp;
		this.recette=recette;
	}
	public void affiche() {
		System.out.println("le nom est: "+nom
				+" le cout : "+" la condition :"+
				condition+" nombre personne : "+nbp+
				" recette total: "+recette);
	}
	public void utilise(Personne p)throws AccesInterditException {
		if (condition.accesPossible( p)==true) {
			nbp++;
		    recette+=cout;
		    System.out.println("accées accepté");
			
		}
		else {
			throw new AccesInterditException("acces refusé");
			
		}
	}
	public double getRecette() {
		return recette;
	}
	public String getNom() {
		return nom;
	}
	public double getCout() {
		return cout;
	}
	public ConditionAge getCondition() {
		return condition;
	}
	public int getNbp() {
		return nbp;
	}

}
