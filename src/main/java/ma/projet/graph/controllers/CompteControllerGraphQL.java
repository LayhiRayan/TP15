package ma.projet.graph.controllers;

import ma.projet.graph.entities.*;
import ma.projet.graph.repositories.CompteRepository;
import ma.projet.graph.repositories.TransactionRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Controller
public class CompteControllerGraphQL {
    private final CompteRepository compteRepository;
    private final TransactionRepository transactionRepository;

    public CompteControllerGraphQL(CompteRepository compteRepository, TransactionRepository transactionRepository) {
        this.compteRepository = compteRepository;
        this.transactionRepository = transactionRepository;
    }

    @QueryMapping
    public List<Compte> allComptes() { return compteRepository.findAll(); }

    @QueryMapping
    public Compte compteById(@Argument Long id) {
        return compteRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Compte " + id + " not found"));
    }

    @MutationMapping
    public Compte saveCompte(@Argument CompteRequest compte) {
        Compte entity = new Compte();
        entity.setSolde(compte.solde() == null ? 0.0 : compte.solde());
        entity.setDateCreation(compte.dateCreation());
        entity.setType(compte.type());
        return compteRepository.save(entity);
    }

    @QueryMapping
    public Map<String, Object> totalSolde() {
        long count = compteRepository.count();
        double sum = compteRepository.sumSoldes();
        return Map.of("count", count, "sum", sum, "average", count == 0 ? 0.0 : sum / count);
    }

    @MutationMapping
    @Transactional
    public Transaction addTransaction(@Argument TransactionRequest transaction) {
        if (transaction == null || transaction.compteId() == null || transaction.type() == null)
            throw new IllegalArgumentException("Le compte et le type d'opération sont obligatoires");
        if (transaction.montant() == null || transaction.montant() <= 0)
            throw new IllegalArgumentException("Le montant doit être supérieur à zéro");
        Compte compte = compteRepository.findById(transaction.compteId())
                .orElseThrow(() -> new IllegalArgumentException("Compte " + transaction.compteId() + " not found"));
        double nouveauSolde = transaction.type() == TypeTransaction.DEPOT
                ? compte.getSolde() + transaction.montant()
                : compte.getSolde() - transaction.montant();
        if (nouveauSolde < 0)
            throw new IllegalArgumentException("Solde insuffisant pour effectuer ce retrait");
        compte.setSolde(nouveauSolde);
        compteRepository.save(compte);
        Transaction entity = new Transaction();
        entity.setMontant(transaction.montant());
        entity.setDate(transaction.date());
        entity.setType(transaction.type());
        entity.setCompte(compte);
        return transactionRepository.save(entity);
    }

    @QueryMapping
    @Transactional(readOnly = true)
    public List<Transaction> compteTransactions(@Argument Long id) {
        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Compte " + id + " not found"));
        return transactionRepository.findByCompte(compte);
    }

    @QueryMapping
    public List<Transaction> allTransactions() { return transactionRepository.findAll(); }

    @QueryMapping
    public Map<String, Object> transactionStats() {
        return Map.of("count", transactionRepository.count(),
                "sumDepots", transactionRepository.sumByType(TypeTransaction.DEPOT),
                "sumRetraits", transactionRepository.sumByType(TypeTransaction.RETRAIT));
    }
}
