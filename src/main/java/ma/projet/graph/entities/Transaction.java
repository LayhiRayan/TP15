package ma.projet.graph.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bank_transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double montant;
    private LocalDate date;
    @Enumerated(EnumType.STRING)
    private TypeTransaction type;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Compte compte;

    public Transaction() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public TypeTransaction getType() { return type; }
    public void setType(TypeTransaction type) { this.type = type; }
    public Compte getCompte() { return compte; }
    public void setCompte(Compte compte) { this.compte = compte; }
}
