package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Media.
 */
@Entity
@Table(name = "media")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Media extends AbstractAuditingEntity implements Serializable {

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

    @Size(max = 512)
    @Column(name = "murl", length = 512)
    private String murl;

    @Lob
    @Column(name = "mlocal")
    private byte[] mlocal;

    @Column(name = "mlocal_content_type")
    private String mlocalContentType;

    @Column(name = "morder")
    private Integer morder;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    private CategoryRef category;

    @ManyToOne
    private CategoryRef storetype;

    @ManyToOne
    @JsonIgnoreProperties(value = { "category" }, allowSetters = true)
    private MediaGrp mediagrp;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Media id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMname() {
        return this.mname;
    }

    public Media mname(String mname) {
        this.setMname(mname);
        return this;
    }

    public void setMname(String mname) {
        this.mname = mname;
    }

    public String getMdesc() {
        return this.mdesc;
    }

    public Media mdesc(String mdesc) {
        this.setMdesc(mdesc);
        return this;
    }

    public void setMdesc(String mdesc) {
        this.mdesc = mdesc;
    }

    public String getMurl() {
        return this.murl;
    }

    public Media murl(String murl) {
        this.setMurl(murl);
        return this;
    }

    public void setMurl(String murl) {
        this.murl = murl;
    }

    public byte[] getMlocal() {
        return this.mlocal;
    }

    public Media mlocal(byte[] mlocal) {
        this.setMlocal(mlocal);
        return this;
    }

    public void setMlocal(byte[] mlocal) {
        this.mlocal = mlocal;
    }

    public String getMlocalContentType() {
        return this.mlocalContentType;
    }

    public Media mlocalContentType(String mlocalContentType) {
        this.mlocalContentType = mlocalContentType;
        return this;
    }

    public void setMlocalContentType(String mlocalContentType) {
        this.mlocalContentType = mlocalContentType;
    }

    public Integer getMorder() {
        return this.morder;
    }

    public Media morder(Integer morder) {
        this.setMorder(morder);
        return this;
    }

    public void setMorder(Integer morder) {
        this.morder = morder;
    }

    public Status getStatus() {
        return this.status;
    }

    public Media status(Status status) {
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

    public Media category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    public CategoryRef getStoretype() {
        return this.storetype;
    }

    public void setStoretype(CategoryRef categoryRef) {
        this.storetype = categoryRef;
    }

    public Media storetype(CategoryRef categoryRef) {
        this.setStoretype(categoryRef);
        return this;
    }

    public MediaGrp getMediagrp() {
        return this.mediagrp;
    }

    public void setMediagrp(MediaGrp mediaGrp) {
        this.mediagrp = mediaGrp;
    }

    public Media mediagrp(MediaGrp mediaGrp) {
        this.setMediagrp(mediaGrp);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Media)) {
            return false;
        }
        return id != null && id.equals(((Media) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Media{" +
            "id=" + getId() +
            ", mname='" + getMname() + "'" +
            ", mdesc='" + getMdesc() + "'" +
            ", murl='" + getMurl() + "'" +
            ", mlocal='" + getMlocal() + "'" +
            ", mlocalContentType='" + getMlocalContentType() + "'" +
            ", morder=" + getMorder() +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
