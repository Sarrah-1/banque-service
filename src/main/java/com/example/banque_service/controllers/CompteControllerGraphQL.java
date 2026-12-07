package com.example.banque_service.controllers;

import com.example.banque_service.entities.*;
import com.example.banque_service.repositories.*;
import com.example.banque_service.dto.TransactionRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Controller
@AllArgsConstructor
public class CompteControllerGraphQL {

    private CompteRepository compteRepository;
    private TransactionRepository transactionRepository;

    @QueryMapping
    public List<Compte> allComptes() {
        return compteRepository.findAll();
    }

    @QueryMapping
    public Compte compteById(@Argument Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Compte " + id + " not found"));
    }

    @MutationMapping
    public Compte saveCompte(@Argument Compte compte) {
        return compteRepository.save(compte);
    }

    @QueryMapping
    public Map<String, Object> totalSolde() {
        long count = compteRepository.count();
        double sum = compteRepository.sumSoldes();
        double average = count > 0 ? sum / count : 0;

        return Map.of(
                "count", count,
                "sum", sum,
                "average", average
        );
    }

    @MutationMapping
    @Transactional
    public Transaction addTransaction(
            @Argument("transaction") TransactionRequest request) {

        Compte compte = compteRepository
                .findById(request.getCompteId())
                .orElseThrow(() -> new RuntimeException(
                        "Compte not found"));

        if (request.getMontant() <= 0) {
            throw new RuntimeException("Montant invalide");
        }

        if (request.getType() == null) {
            throw new RuntimeException("Type obligatoire");
        }

        if (request.getType() == TypeTransaction.DEPOT) {
            compte.setSolde(
                    compte.getSolde() + request.getMontant());
        } else {
            if (compte.getSolde() < request.getMontant()) {
                throw new RuntimeException("Solde insuffisant");
            }

            compte.setSolde(
                    compte.getSolde() - request.getMontant());
        }

        compteRepository.save(compte);

        Transaction transaction = new Transaction();
        transaction.setMontant(request.getMontant());
        transaction.setDate(request.getDate());
        transaction.setType(request.getType());
        transaction.setCompte(compte);

        return transactionRepository.save(transaction);
    }

    @QueryMapping
    public List<Transaction> compteTransactions(@Argument Long id) {

        Compte compte = compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Compte not found"));

        return transactionRepository.findByCompte(compte);
    }

    @QueryMapping
    public List<Transaction> allTransactions() {
        return transactionRepository.findAll();
    }

    @QueryMapping
    public Map<String, Object> transactionStats() {

        long count = transactionRepository.count();

        double sumDepots =
                transactionRepository.sumByType(TypeTransaction.DEPOT);

        double sumRetraits =
                transactionRepository.sumByType(TypeTransaction.RETRAIT);

        return Map.of(
                "count", count,
                "sumDepots", sumDepots,
                "sumRetraits", sumRetraits
        );
    }
}