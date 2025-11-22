
package exam2014;
public class Test {
    public static void main(String[] args) {

        ParcAttraction p = new ParcAttraction("CarthageLand", 5000);

        ConditionAge c1 = new ConditionAge(50);
        ConditionAge c2 = new ConditionAge(0);

        Attraction a1 = new Attraction("Train Fou", 8.0, c1, 0, 0);
        Attraction a2 = new Attraction("Mini Carrousel", 3.0, c2, 0, 0);

        p.ajouteAttraction(a1);
        p.ajouteAttraction(a2);

        Personne x =new Personne(20,165,"siwar");
        Personne y= new Personne(13,150,"Mariem");
        int nbp=a1.getNbp();
        double recette=a1.getRecette();
        double cout=a1.getCout();
        try {
            a1.utilise(x);
        } catch (AccesInterditException e) {
            System.out.println("Erreur: " + e.getMessage());
        }

        try {
            a1.utilise(x);
        } catch (AccesInterditException e) {
            System.out.println("Erreur: " + e.getMessage());
        }

        try {
            a1.utilise(y);
        } catch (AccesInterditException e) {
            System.out.println("Erreur: " + e.getMessage());
        }

        try {
            a2.utilise(x);
        } catch (AccesInterditException e) {
            System.out.println("Erreur: " + e.getMessage());
        }

        try {
            a2.utilise(y);
        } catch (AccesInterditException e) {
            System.out.println("Erreur: " + e.getMessage());
        }

        p.affiche();

        System.out.println("Recette totale = " + p.getRecette());
    }
}