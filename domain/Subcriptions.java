package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import java.time.Instant;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Subcriptions.
 */
@Entity
@Table(name = "subcriptions")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Subcriptions extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "subsname", length = 50, nullable = false)
    private String subsname;

    @NotNull
    @Size(max = 255)
    @Column(name = "subsdesc", length = 255, nullable = false)
    private String subsdesc;

    @NotNull
    @Column(name = "subsprice", nullable = false)
    private Float subsprice;

    @NotNull
    @Column(name = "subsperiod", nullable = false)
    private Integer subsperiod;

    @Column(name = "offer")
    private Float offer;

    @Column(name = "offerstart")
    private Instant offerstart;

    @Column(name = "offerend")
    private Instant offerend;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Subcriptions id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubsname() {
        return this.subsname;
    }

    public Subcriptions subsname(String subsname) {
        this.setSubsname(subsname);
        return this;
    }

    public void setSubsname(String subsname) {
        this.subsname = subsname;
    }

    public String getSubsdesc() {
        return this.subsdesc;
    }

    public Subcriptions subsdesc(String subsdesc) {
        this.setSubsdesc(subsdesc);
        return this;
    }

    public void setSubsdesc(String subsdesc) {
        this.subsdesc = subsdesc;
    }

    public Float getSubsprice() {
        return this.subsprice;
    }

    public Subcriptions subsprice(Float subsprice) {
        this.setSubsprice(subsprice);
        return this;
    }

    public void setSubsprice(Float subsprice) {
        this.subsprice = subsprice;
    }

    public Integer getSubsperiod() {
        return this.subsperiod;
    }

    public Subcriptions subsperiod(Integer subsperiod) {
        this.setSubsperiod(subsperiod);
        return this;
    }

    public void setSubsperiod(Integer subsperiod) {
        this.subsperiod = subsperiod;
    }

    public Float getOffer() {
        return this.offer;
    }

    public Subcriptions offer(Float offer) {
        this.setOffer(offer);
        return this;
    }

    public void setOffer(Float offer) {
        this.offer = offer;
    }

    public Instant getOfferstart() {
        return this.offerstart;
    }

    public Subcriptions offerstart(Instant offerstart) {
        this.setOfferstart(offerstart);
        return this;
    }

    public void setOfferstart(Instant offerstart) {
        this.offerstart = offerstart;
    }

    public Instant getOfferend() {
        return this.offerend;
    }

    public Subcriptions offerend(Instant offerend) {
        this.setOfferend(offerend);
        return this;
    }

    public void setOfferend(Instant offerend) {
        this.offerend = offerend;
    }

    public Status getStatus() {
        return this.status;
    }

    public Subcriptions status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Subcriptions)) {
            return false;
        }
        return id != null && id.equals(((Subcriptions) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Subcriptions{" +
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
