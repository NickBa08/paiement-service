package com.asystresources.demo.paiement.feature.paiement.service;

import com.asystresources.demo.paiement.feature.paiement.dto.PaiementDto;
import java.util.List;

public interface PaiementService {

    List<PaiementDto> findAll();

    PaiementDto findById(Long id);
}
