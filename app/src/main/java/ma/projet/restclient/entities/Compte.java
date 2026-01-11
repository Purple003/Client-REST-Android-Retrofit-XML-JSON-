package ma.projet.restclient.entities;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;
// javax.xml.bind.annotation is often not available on Android without extra libs, sticking to simplexml annotations primarily 
// but user code had imports for javax.xml.bind.annotation.XmlElement. I will include them but they might need the jaxb dependency.
// Given simplexml is the primary one used by the simplexml converter, I will focus on that, but the user code had both.
// Wait, the user code uses @XmlElement (JAXB) for Getters and @Element (SimpleXML) for fields? That's mixed. 
// Standard pattern with SimpleXML is just annotating fields OR getters. 
// I will stick to what the user provided EXACTLY to match the "TP" instructions.
import javax.xml.bind.annotation.XmlElement;

@Root(name = "item", strict = false)
public class Compte {
    @Element(name = "id", required = false)
    private Long id;

    @Element(name = "solde")
    private double solde;

    @Element(name = "type")
    private String type;

    @Element(name = "dateCreation")
    private String dateCreation;

    // Constructeur par défaut
    public Compte() {
    }

    // Constructeur avec paramètres
    public Compte(Long id, double solde, String type, String dateCreation) {
        this.id = id;
        this.solde = solde;
        this.type = type;
        this.dateCreation = dateCreation;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }

    // Getters
    @XmlElement(name = "id")
    public Long getId() {
        return id;
    }

    @XmlElement(name = "solde")
    public double getSolde() {
        return solde;
    }

    @XmlElement(name = "type")
    public String getType() {
        return type;
    }

    @XmlElement(name = "dateCreation")
    public String getDateCreation() {
        return dateCreation;
    }

    // Méthode toString pour le débogage
    @Override
    public String toString() {
        return "Compte{" +
                "id=" + id +
                ", solde=" + solde +
                ", type='" + type + '\'' +
                ", dateCreation='" + dateCreation + '\'' +
                '}';
    }
}
