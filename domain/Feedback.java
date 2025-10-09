package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Feedback.
 */
@Entity
@Table(name = "feedback")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Feedback extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Size(max = 512)
    @Column(name = "remarks", length = 512)
    private String remarks;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    private CategoryRef category;

    @ManyToOne
    @JsonIgnoreProperties(value = { "tutorial" }, allowSetters = true)
    private Section section;

    @ManyToOne
    @JsonIgnoreProperties(value = { "category" }, allowSetters = true)
    private MediaGrp mediagrp;

    @ManyToOne
    private User user;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Feedback id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public Feedback remarks(String remarks) {
        this.setRemarks(remarks);
        return this;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Status getStatus() {
        return this.status;
    }

    public Feedback status(Status status) {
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

    public Feedback category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    public Section getSection() {
        return this.section;
    }

    public void setSection(Section section) {
        this.section = section;
    }

    public Feedback section(Section section) {
        this.setSection(section);
        return this;
    }

    public MediaGrp getMediagrp() {
        return this.mediagrp;
    }

    public void setMediagrp(MediaGrp mediaGrp) {
        this.mediagrp = mediaGrp;
    }

    public Feedback mediagrp(MediaGrp mediaGrp) {
        this.setMediagrp(mediaGrp);
        return this;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Feedback user(User user) {
        this.setUser(user);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Feedback)) {
            return false;
        }
        return id != null && id.equals(((Feedback) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Feedback{" +
            "id=" + getId() +
            ", remarks='" + getRemarks() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
