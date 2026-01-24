package iut.gon.gribouille.modele;

/**
 Stocke une Figure "Etoile"
 */
public class Etoile extends Figure {
  /**
   Le point central de l'étoile
   */
  private Point centre;

  /**
   Le rayon de l'étoile (distance du centre aux pointes extérieures)
   */
  private double rayon;

  /**
   Le nombre de branches de l'étoile
   */
  private int nombreBranches;

  /**
   Crée une étoile avec une épaisseur, une couleur et un centre
   */
  public Etoile(int epaisseur, String couleur, double xc, double yc) {
    super(epaisseur, couleur);
    centre = new Point(xc, yc);
    rayon = 0;
    nombreBranches = 5;
  }

  /**
   Crée une étoile avec une épaisseur, une couleur, un centre et un rayon
   */
  public Etoile(int epaisseur, String couleur, double xc, double yc, double rayon) {
    super(epaisseur, couleur);
    centre = new Point(xc, yc);
    this.rayon = rayon;
    nombreBranches = 5;
  }

  /**
   Retourne le point central de l'étoile
   */
  public Point getCentre() {
    return centre;
  }

  /**
   Retourne le rayon de l'étoile
   */
  public double getRayon() {
    return rayon;
  }

  /**
   Modifie le rayon de l'étoile
   */
  public void setRayon(double rayon) {
    this.rayon = rayon;
  }

  /**
   Retourne le nombre de branches de l'étoile
   */
  public int getNombreBranches() {
    return nombreBranches;
  }

  public Figure changeCouleur(String nouvelleCouleur) {
    return new Etoile(epaisseur, nouvelleCouleur, centre.getX(), centre.getY(), rayon);
  }

  public Figure changeEpaisseur(int nouvelleEpaisseur) {
    return new Etoile(nouvelleEpaisseur, couleur, centre.getX(), centre.getY(), rayon);
  }

}
