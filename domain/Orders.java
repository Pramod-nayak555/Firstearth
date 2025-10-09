package com.blute.fearth.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Orders.
 */
@Entity
@Table(name = "orders")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Orders extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "qnty")
    private Integer qnty;

    @ManyToOne
    private User user;

    @ManyToOne
    @JsonIgnoreProperties(value = { "mediagrp" }, allowSetters = true)
    private Merchandize merchandize;

    @ManyToOne
    @JsonIgnoreProperties(value = { "user", "property" }, allowSetters = true)
    private Dispatch discpatch;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Orders id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQnty() {
        return this.qnty;
    }

    public Orders qnty(Integer qnty) {
        this.setQnty(qnty);
        return this;
    }

    public void setQnty(Integer qnty) {
        this.qnty = qnty;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Orders user(User user) {
        this.setUser(user);
        return this;
    }

    public Merchandize getMerchandize() {
        return this.merchandize;
    }

    public void setMerchandize(Merchandize merchandize) {
        this.merchandize = merchandize;
    }

    public Orders merchandize(Merchandize merchandize) {
        this.setMerchandize(merchandize);
        return this;
    }

    public Dispatch getDiscpatch() {
        return this.discpatch;
    }

    public void setDiscpatch(Dispatch dispatch) {
        this.discpatch = dispatch;
    }

    public Orders discpatch(Dispatch dispatch) {
        this.setDiscpatch(dispatch);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Orders)) {
            return false;
        }
        return id != null && id.equals(((Orders) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Orders{" +
            "id=" + getId() +
            ", qnty=" + getQnty() +
            "}";
    }
}
