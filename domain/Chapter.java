package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Chapter.
 */
@Entity
@Table(name = "chapter")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Chapter extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 50)
    @Column(name = "cname", length = 50, nullable = false)
    private String cname;

    @NotNull
    @Size(max = 255)
    @Column(name = "cdesc", length = 255, nullable = false)
    private String cdesc;

    @Column(name = "corder")
    private Integer corder;

    @Column(name = "views")
    private Integer views;

    @Column(name = "likes")
    private Integer likes;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @JsonIgnoreProperties(value = { "category", "storetype", "mediagrp" }, allowSetters = true)
    @OneToOne
    @JoinColumn(unique = true)
    private Media media;

    @ManyToOne
    @JsonIgnoreProperties(value = { "tutorial" }, allowSetters = true)
    private Section section;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Chapter id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCname() {
        return this.cname;
    }

    public Chapter cname(String cname) {
        this.setCname(cname);
        return this;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public String getCdesc() {
        return this.cdesc;
    }

    public Chapter cdesc(String cdesc) {
        this.setCdesc(cdesc);
        return this;
    }

    public void setCdesc(String cdesc) {
        this.cdesc = cdesc;
    }

    public Integer getCorder() {
        return this.corder;
    }

    public Chapter corder(Integer corder) {
        this.setCorder(corder);
        return this;
    }

    public void setCorder(Integer corder) {
        this.corder = corder;
    }

    public Integer getViews() {
        return this.views;
    }

    public Chapter views(Integer views) {
        this.setViews(views);
        return this;
    }

    public void setViews(Integer views) {
        this.views = views;
    }

    public Integer getLikes() {
        return this.likes;
    }

    public Chapter likes(Integer likes) {
        this.setLikes(likes);
        return this;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    public Status getStatus() {
        return this.status;
    }

    public Chapter status(Status status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Media getMedia() {
        return this.media;
    }

    public void setMedia(Media media) {
        this.media = media;
    }

    public Chapter media(Media media) {
        this.setMedia(media);
        return this;
    }

    public Section getSection() {
        return this.section;
    }

    public void setSection(Section section) {
        this.section = section;
    }

    public Chapter section(Section section) {
        this.setSection(section);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Chapter)) {
            return false;
        }
        return id != null && id.equals(((Chapter) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Chapter{" +
            "id=" + getId() +
            ", cname='" + getCname() + "'" +
            ", cdesc='" + getCdesc() + "'" +
            ", corder=" + getCorder() +
            ", views=" + getViews() +
            ", likes=" + getLikes() +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
