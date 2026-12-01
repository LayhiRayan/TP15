package ma.projet.graph.entities;

import java.time.LocalDate;

public record CompteRequest(Double solde, LocalDate dateCreation, TypeCompte type) {}
