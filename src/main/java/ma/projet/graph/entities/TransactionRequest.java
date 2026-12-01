package ma.projet.graph.entities;

import java.time.LocalDate;

public record TransactionRequest(Long compteId, Double montant, LocalDate date, TypeTransaction type) {}
