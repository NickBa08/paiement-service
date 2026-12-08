package com.asystresources.demo.paiement.feature.paiement.controller;

import com.asystresources.demo.common.response.ApiResponse;
import com.asystresources.demo.paiement.feature.paiement.dto.PaiementDto;
import com.asystresources.demo.paiement.feature.paiement.service.PaiementService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/paiements")
public class PaiementController {

    private final PaiementService paiementService;

    public PaiementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @GetMapping
    public ApiResponse<List<PaiementDto>> findAll() {
        return ApiResponse.ok(paiementService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<PaiementDto> findById(@PathVariable Long id) {
        PaiementDto paiement = paiementService.findById(id);
        return paiement == null ? ApiResponse.notFound("Paiement " + id + " introuvable") : ApiResponse.ok(paiement);
    }
}
