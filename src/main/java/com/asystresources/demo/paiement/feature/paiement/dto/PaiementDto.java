package com.asystresources.demo.paiement.feature.paiement.dto;

public class PaiementDto {

    private Long id;
    private Long contratId;
    private Double montant;

    public PaiementDto() {
    }

    public PaiementDto(Long id, Long contratId, Double montant) {
        this.id = id;
        this.contratId = contratId;
        this.montant = montant;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getContratId() {
        return contratId;
    }

    public void setContratId(Long contratId) {
        this.contratId = contratId;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }
}
