package com.blute.fearth.service.dto;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import javax.validation.constraints.*;

/**
 * A DTO for the {@link com.blute.fearth.domain.Subcriptions} entity.
 */
public class SubcriptionsDTO extends AbstractAuditingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 50)
    private String subsname;

    @NotNull
    @Size(max = 255)
    private String subsdesc;

    @NotNull
    private Float subsprice;

    @NotNull
    private Integer subsperiod;

    private Float offer;

    private Instant offerstart;

    private Instant offerend;

    private Status status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubsname() {
        return subsname;
    }

    public void setSubsname(String subsname) {
        this.subsname = subsname;
    }

    public String getSubsdesc() {
        return subsdesc;
    }

    public void setSubsdesc(String subsdesc) {
        this.subsdesc = subsdesc;
    }

    public Float getSubsprice() {
        return subsprice;
    }

    public void setSubsprice(Float subsprice) {
        this.subsprice = subsprice;
    }

    public Integer getSubsperiod() {
        return subsperiod;
    }

    public void setSubsperiod(Integer subsperiod) {
        this.subsperiod = subsperiod;
    }

    public Float getOffer() {
        return offer;
    }

    public void setOffer(Float offer) {
        this.offer = offer;
    }

    public Instant getOfferstart() {
        return offerstart;
    }

    public void setOfferstart(Instant offerstart) {
        this.offerstart = offerstart;
    }

    public Instant getOfferend() {
        return offerend;
    }

    public void setOfferend(Instant offerend) {
        this.offerend = offerend;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SubcriptionsDTO)) {
            return false;
        }

        SubcriptionsDTO subcriptionsDTO = (SubcriptionsDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, subcriptionsDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SubcriptionsDTO{" +
            "id=" + getId() +
            ", subsname='" + getSubsname() + "'" +
            ", subsdesc='" + getSubsdesc() + "'" +
            ", subsprice=" + getSubsprice() +
            ", subsperiod=" + getSubsperiod() +
            ", offer=" + getOffer() +
            ", offerstart='" + getOfferstart() + "'" +
            ", offerend='" + getOfferend() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
