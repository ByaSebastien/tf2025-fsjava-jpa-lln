package be.bstorm.dal.entities.avion;

public enum AvionTypeDemo {
    AirbusA320("Airbus", "A320", 2500, 320);

    public final String constructeur;
    public final String model;
    public final int moteurPuiss;
    public final int nbPassagers;

    AvionTypeDemo(String constructeur, String model, int moteurPuiss, int nbPassagers) {
        this.constructeur = constructeur;
        this.model = model;
        this.moteurPuiss = moteurPuiss;
        this.nbPassagers = nbPassagers;
    }
}
