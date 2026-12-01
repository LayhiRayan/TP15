package ma.projet.graph.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double solde;
    private LocalDate dateCreation;
    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    public Compte() {}
    public Compte(Long id, double solde, LocalDate dateCreation, TypeCompte type) {
        this.id = id; this.solde = solde; this.dateCreation = dateCreation; this.type = type;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }
    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }
    public TypeCompte getType() { return type; }
    public void setType(TypeCompte type) { this.type = type; }
}
