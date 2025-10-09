package com.blute.fearth.domain;

import com.blute.fearth.domain.enumeration.Status;
import java.io.Serializable;
import javax.persistence.*;
import javax.validation.constraints.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Tutorial.
 */
@Entity
@Table(name = "tutorial")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Tutorial extends AbstractAuditingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 90)
    @Column(name = "tname", length = 90, nullable = false)
    private String tname;

    @NotNull
    @Size(max = 255)
    @Column(name = "tdesc", length = 255, nullable = false)
    private String tdesc;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @ManyToOne
    private CategoryRef category;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Tutorial id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTname() {
        return this.tname;
    }

    public Tutorial tname(String tname) {
        this.setTname(tname);
        return this;
    }

    public void setTname(String tname) {
        this.tname = tname;
    }

    public String getTdesc() {
        return this.tdesc;
    }

    public Tutorial tdesc(String tdesc) {
        this.setTdesc(tdesc);
        return this;
    }

    public void setTdesc(String tdesc) {
        this.tdesc = tdesc;
    }

    public Status getStatus() {
        return this.status;
    }

    public Tutorial status(Status status) {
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

    public Tutorial category(CategoryRef categoryRef) {
        this.setCategory(categoryRef);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tutorial)) {
            return false;
        }
        return id != null && id.equals(((Tutorial) o).id);
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Tutorial{" +
            "id=" + getId() +
            ", tname='" + getTname() + "'" +
            ", tdesc='" + getTdesc() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
}
