package com.asystresources.demo.paiement.feature.paiement.service;

import com.asystresources.demo.paiement.feature.paiement.dto.PaiementDto;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Données en mémoire pour l'exemple (pas de base de données).
 */
@Service
public class PaiementServiceImpl implements PaiementService {

    private final List<PaiementDto> paiements = List.of(
            new PaiementDto(1L, 1L, 150000.0),
            new PaiementDto(2L, 2L, 82000.0));

    @Override
    public List<PaiementDto> findAll() {
        return paiements;
    }

    @Override
    public PaiementDto findById(Long id) {
        return paiements.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
    }
}
