package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Advertisement.
 */
@Entity
@Table(name = "advertisement")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Advertisement extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "advname", length = 50, nullable = false)
    private String advname;

    @NotNull
    @Size(max = 255)
    @Column(name = "advdesc", length = 255, nullable = false)
    private String advdesc;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    private CategoryRef category;

    @ManyToOne
    @JsonIgnoreProperties(value = { "category" }, allowSetters = true)
    private MediaGrp mediagrp;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Advertisement id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAdvname() {
        return this.advname;
    }

    public Advertisement advname(String advname) {
        this.setAdvname(advname);
        return this;
    }

    public void setAdvname(String advname) {
        this.advname = advname;
    }

    public String getAdvdesc() {
        return this.advdesc;
    }

    public Advertisement advdesc(String advdesc) {
        this.setAdvdesc(advdesc);
        return this;
    }

    public void setAdvdesc(String advdesc) {
        this.advdesc = advdesc;
    }

    public Status getStatus() {
        return this.status;
    }

    public Advertisement status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public CategoryRef getCategory() {
        return this.category;
    }

    public void setCategory(CategoryRef categoryRef) {
        this.category = categoryRef;
    }

    public Advertisement category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    public MediaGrp getMediagrp() {
        return this.mediagrp;
    }

    public void setMediagrp(MediaGrp mediaGrp) {
        this.mediagrp = mediaGrp;
    }

    public Advertisement mediagrp(MediaGrp mediaGrp) {
        this.setMediagrp(mediaGrp);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Advertisement)) {
            return false;
        }
        return id != null && id.equals(((Advertisement) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Advertisement{" +
            "id=" + getId() +
            ", advname='" + getAdvname() + "'" +
            ", advdesc='" + getAdvdesc() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
