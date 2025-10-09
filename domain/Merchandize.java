package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Merchandize.
 */
@Entity
@Table(name = "merchandize")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Merchandize extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "mname", length = 50, nullable = false)
    private String mname;

    @NotNull
    @Size(max = 255)
    @Column(name = "mdesc", length = 255, nullable = false)
    private String mdesc;

    @NotNull
    @Column(name = "mprice", nullable = false)
    private Float mprice;

    @Column(name = "moffer")
    private Float moffer;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @JsonIgnoreProperties(value = { "category" }, allowSetters = true)
    @OneToOne
    @JoinColumn(unique = true)
    private MediaGrp mediagrp;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Merchandize id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMname() {
        return this.mname;
    }

    public Merchandize mname(String mname) {
        this.setMname(mname);
        return this;
    }

    public void setMname(String mname) {
        this.mname = mname;
    }

    public String getMdesc() {
        return this.mdesc;
    }

    public Merchandize mdesc(String mdesc) {
        this.setMdesc(mdesc);
        return this;
    }

    public void setMdesc(String mdesc) {
        this.mdesc = mdesc;
    }

    public Float getMprice() {
        return this.mprice;
    }

    public Merchandize mprice(Float mprice) {
        this.setMprice(mprice);
        return this;
    }

    public void setMprice(Float mprice) {
        this.mprice = mprice;
    }

    public Float getMoffer() {
        return this.moffer;
    }

    public Merchandize moffer(Float moffer) {
        this.setMoffer(moffer);
        return this;
    }

    public void setMoffer(Float moffer) {
        this.moffer = moffer;
    }

    public Status getStatus() {
        return this.status;
    }

    public Merchandize status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public MediaGrp getMediagrp() {
        return this.mediagrp;
    }

    public void setMediagrp(MediaGrp mediaGrp) {
        this.mediagrp = mediaGrp;
    }

    public Merchandize mediagrp(MediaGrp mediaGrp) {
        this.setMediagrp(mediaGrp);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Merchandize)) {
            return false;
        }
        return id != null && id.equals(((Merchandize) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Merchandize{" +
            "id=" + getId() +
            ", mname='" + getMname() + "'" +
            ", mdesc='" + getMdesc() + "'" +
            ", mprice=" + getMprice() +
            ", moffer=" + getMoffer() +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
