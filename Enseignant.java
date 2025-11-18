package TP10;
import java.io.Serializable;
import java.util.Date;
public class Enseignant extends Employe implements Serializable {
    private String discipline;
    private int nbHeure;

    public Enseignant(String discipline, int nbHeure, Date dateRecrutement, int ppr, 
            String nomComplet, String email, Date dateNaissance) {
super(dateRecrutement, ppr, nomComplet, email, dateNaissance);
this.discipline = discipline;
this.nbHeure = nbHeure;
}
    public boolean isOfTheSameClassAs(Object o) {
        return this.getClass() == o.getClass();
    }
    
    public String toString() {
        return super.toString() + ", Discipline: " + discipline + ", Nombre d'heures: " + nbHeure;
    }    
    
    public void afficher() {
        System.out.println(this.toString());
    }
}

